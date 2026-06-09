package org.example.dataprocessing.models;

// Класс для хранения аргументов командной строки
public class InputArgs {

    private String inputFile; // Имя входного файла
    private String outputFile; // Имя выходного файла (может быть null)

    public InputArgs(String inputFile, String outputFile) {
        this.inputFile = inputFile;
        this.outputFile = outputFile;
    }

    public String getInputFile() {
        return inputFile;
    }

    public String getOutputFile() {
        return outputFile;
    }
}