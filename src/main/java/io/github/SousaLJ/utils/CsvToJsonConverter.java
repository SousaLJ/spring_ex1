package io.github.SousaLJ.utils;

import de.siegmar.fastcsv.reader.CsvReader;
import de.siegmar.fastcsv.reader.NamedCsvRecord;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CsvToJsonConverter {

    public static String convert(String csvContent) throws Exception {
        List<Map<String, Object>> lista = new ArrayList<>();
        try (CsvReader<NamedCsvRecord> csv = CsvReader.builder().ofNamedCsvRecord(csvContent)) {
            csv.forEach(record -> {
                Map<String, Object> item = new LinkedHashMap<>();
                item.put("nome", record.getField("nome"));
                item.put("idade", Integer.parseInt(record.getField("idade")));
                item.put("cpf", record.getField("cpf"));
                item.put("curso", record.getField("curso"));

                lista.add(item);
            });
        } catch (Exception e) {
            throw new RuntimeException("Erro ao ler o CSV: " + e.getMessage());
        }

        String json = getJsonString(lista);
        return json;
    }

    private static String getJsonString( List<Map<String, Object>> lista){
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(lista);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar JSON: " + e.getMessage());
        }
    }
}
