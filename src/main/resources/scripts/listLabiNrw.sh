METAFACTURE_RUNNER=$1

# Only downloads the file if the download file is newer than the older version
echo "Download current GND Person Marc Dump" && date
cd src/resources/scripts/input/
wget -N https://data.dnb.de/GND/authorities-gnd-person_dnbmarc.mrc.gz
cd ../../../..

# Use Metafacture to filter all records with 667 $$a labi-nrw and only keep their id
echo "Filter all labi-nrw persons with metafacture" && date
$METAFACTURE_RUNNER -f 'src/resources/scripts/filterLabiNrw.flux'

# Sort the result list
echo "Sort result" && date
sort -no src/resources/scripts/output/labiNrw.txt src/resources/scripts/output/labiNrw.txt

# Filter labiNrw.txt to only persons that have a depiction
API_URL="${GND_API:-http://quaoar13:7101/gnd}"
OUT=src/main/resources/scripts/output/labiNrw.txt
echo "Filter to persons with depiction via $API_URL" && date
TMP_IDS=$(mktemp)
curl -sf "$API_URL/search?q=depiction%3A*&format=json%3AgndIdentifier&size=7500" \
  | jq -r '.[].label' > "$TMP_IDS"
LC_ALL=C sort -u -o "$OUT" \
  <(comm -12 \
    <(LC_ALL=C sort -u "$OUT") \
    <(LC_ALL=C sort -u "$TMP_IDS"))
rm -f "$TMP_IDS"

echo "Done ($(wc -l < "$OUT") persons with depiction)" && date
