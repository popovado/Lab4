package org.example.dataprocessing.gui;
import org.example.dataprocessing.core.DataProcessor;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class WindowApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Data Processor GUI");

        // Создаем компоненты интерфейса
        TextArea textAreaInput = new TextArea();
        textAreaInput.setPromptText("Введите числа, каждое с новой строки...");

        Button buttonProcess = new Button("Обработать");
        ListView<String> listViewOutput = new ListView<>();

        VBox inputBox = new VBox(5, textAreaInput, buttonProcess);
        inputBox.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setTop(inputBox);
        root.setCenter(listViewOutput);

        Scene scene = new Scene(root, 600, 400);

        // Обработчик нажатия на кнопку
        buttonProcess.setOnAction(e -> {
            String inputText = textAreaInput.getText();
            // Разбиваем текст на строки
            String[] inputLines = inputText.split("\n");

            // Создаем экземпляр процессора и вызываем конвейер
            DataProcessor processor = new DataProcessor();
            String[] resultLines = processor.processPipeline(inputLines);

            // Отображаем результат в ListView
            listViewOutput.getItems().clear();
            listViewOutput.getItems().addAll(resultLines);
        });

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}