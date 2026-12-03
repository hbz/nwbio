// Input file is downloaded by bash script "listLabiNrw.sh"

FLUX_DIR + "input/authorities-gnd-person_dnbmarc.mrc.gz"
| open-file
// The input file is only one line with n records.
| as-records
| decode-marc21

| fix("# Interate over 667 and only keep records that habve labi-nrw in $$a

    do list(path:'667  ','var':'$i')
            if any_contain('$i.a','labi-nrw')
                add_field('fromNRW','true')
            end
        end
        unless exists('fromNRW')
            reject()
        end
        retain('001')")
// Only keeps the value of the incoming element.
| literal-to-object
| write(FLUX_DIR + "/output/labiNrw.txt")
;