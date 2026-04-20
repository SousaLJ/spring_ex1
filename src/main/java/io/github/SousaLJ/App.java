package io.github.SousaLJ;

import io.github.SousaLJ.utils.CsvFileReader;
import io.github.SousaLJ.utils.CsvToJsonConverter;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello World!");

        String csv =
                CsvFileReader.readCsvAsString(
                        "dados.csv"
                );

        String json =
                CsvToJsonConverter.convert(csv);

        System.out.println(json);
    }
}
