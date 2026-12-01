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

echo "Done" && date