package org.example.dataprocessing.console;

import org.example.dataprocessing.core.DataProcessor;
import org.example.dataprocessing.core.FileUtils;
import org.example.dataprocessing.models.InputArgs;

import java.util.List;

public class ConsoleApp {

    public static void main(String[] args) {
        // Шаг 1: Разбор аргументов командной строки
        InputArgs inputArgs = parseArgs(args);
        if (inputArgs == null) {
            System.err.println("Ошибка: неверные аргументы. Использование: java -jar app.jar -i <input.txt> [-o <output.txt>]");
            return;
        }

        // Шаг 2: Чтение входных данных из файла
        List<String> inputLines = FileUtils.readLines(inputArgs.getInputFile());
        if (inputLines.isEmpty()) {
            System.err.println("Ошибка: не удалось прочитать входной файл или он пуст.");
            return;
        }

        // Шаг 3: Обработка через конвейер
        DataProcessor processor = new DataProcessor();
        String[] resultLines = processor.processPipeline(inputLines.toArray(new String[0]));

        // Шаг 4: Вывод в консоль
        System.out.println("Результат обработки:");
        for (String line : resultLines) {
            System.out.println(line);
        }

        // Шаг 5: Запись в файл, если указан outputFile
        if (inputArgs.getOutputFile() != null) {
            boolean success = FileUtils.writeLines(inputArgs.getOutputFile(), new java.util.ArrayList<>(java.util.Arrays.asList(resultLines)));
            if (success) {
                System.out.println("Результат записан в: " + inputArgs.getOutputFile());
            } else {
                System.err.println("Ошибка записи в файл: " + inputArgs.getOutputFile());
            }
        }
    }

    /**
     * Разбирает аргументы командной строки.
     * Поддерживает формат:
     * -i input.txt [-o output.txt]
     *
     * @param args аргументы командной строки
     * @return объект InputArgs или null при ошибке
     */
    private static InputArgs parseArgs(String[] args) {
        if (args.length < 2 || args.length > 4) {
            return null;
        }

        String inputFile = null;
        String outputFile = null;

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-i":
                    if (i + 1 < args.length) {
                        inputFile = args[++i];
                    } else {
                        return null;
                    }
                    break;
                case "-o":
                    if (i + 1 < args.length) {
                        outputFile = args[++i];
                    } else {
                        return null;
                    }
                    break;
                default:
                    return null; // Неизвестный аргумент
            }
        }

        if (inputFile == null) {
            return null;
        }

        return new InputArgs(inputFile, outputFile);
    }
}