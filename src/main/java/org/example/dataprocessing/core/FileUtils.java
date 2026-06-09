package org.example.dataprocessing.core;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

// Утилиты для работы с файлами
public class FileUtils {

    /**
     * Читает строки из файла по указанному пути.
     *
     * @param filePath путь к файлу
     * @return список строк из файла, или пустой список при ошибке
     */
    public static List<String> readLines(String filePath) {
        try {
            return Files.readAllLines(Paths.get(filePath));
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + filePath + " — " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Записывает строки в файл по указанному пути.
     *
     * @param filePath путь к файлу
     * @param lines список строк для записи
     * @return true, если запись успешна, иначе false
     */
    public static boolean writeLines(String filePath, List<String> lines) {
        try {
            Files.write(Paths.get(filePath), lines);
            return true;
        } catch (IOException e) {
            System.err.println("Ошибка записи в файл: " + filePath + " — " + e.getMessage());
            return false;
        }
    }
}