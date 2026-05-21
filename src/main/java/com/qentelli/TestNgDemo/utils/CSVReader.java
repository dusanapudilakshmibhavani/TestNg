package com.qentelli.TestNgDemo.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {

    public static Object[][] readCSV(String path) {

        List<Object[]> data =
                new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                    new FileReader(path));

            String line;

            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] values =
                        line.split(",");

                data.add(values);
            }

            br.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        Object[][] array =
                new Object[data.size()][];

        return data.toArray(array);
    }
}