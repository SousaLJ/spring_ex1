package io.github.SousaLJ.utils;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/** @author Leonardo Sousa (github SousaLJ)
 * Classe que lida com a leitura de arquivos CSV.
 * Ela utiliza o classloader para acessar o arquivo dentro do classpath e lê seu conteúdo como uma string.
 * Se o arquivo não for encontrado, lança uma exceção.
 **/
public class CsvFileReader {
    public static String readCsvAsString(String fileName) throws Exception {

        InputStream inputStream = CsvFileReader.class
                .getClassLoader()
                .getResourceAsStream(fileName);

        if (inputStream == null) {
            throw new RuntimeException("Arquivo não encontrado.");
        }
        //Lé o conteúdo do arquivo e converte para string usando UTF-8
        return new String(
                inputStream.readAllBytes(),
                StandardCharsets.UTF_8
        );
    }
}