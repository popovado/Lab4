package org.example.dataprocessing.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Класс для обработки данных
public class DataProcessor {

    /**
     * Обрабатывает список целых чисел по варианту 2.
     * Возвращает числа, которые остаются на своих местах при сортировке исходного списка по возрастанию.
     *
     * @param list Входной список целых чисел.
     * @return Новый список, содержащий числа, оставшиеся на своих местах после сортировки.
     */
    public static List<Integer> processVariant2(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList<>(); // Возвращаем пустой список, если входной пуст
        }

        // Создаем копию исходного списка и сортируем её
        List<Integer> sortedList = new ArrayList<>(list);
        Collections.sort(sortedList);

        List<Integer> result = new ArrayList<>();

        // Проходим по исходному списку и сравниваем элементы с отсортированным
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(sortedList.get(i))) {
                result.add(list.get(i));
            }
        }

        return result;
    }

    /**
     * Основной конвейер обработки данных.
     * 1. Преобразует массив строк в список целых чисел (обрабатывая ошибки).
     * 2. Вызывает processVariant2 для обработки чисел.
     * 3. Преобразует полученный список целых чисел обратно в массив строк.
     *
     * @param data Массив строк, представляющих числа.
     * @return Массив строк с результатами обработки или пустой массив в случае ошибки.
     */
    public String[] processPipeline(String[] data) {
        if (data == null) {
            return new String[0]; // Возвращаем пустой массив, если входной null
        }

        List<Integer> numbers = new ArrayList<>();
        // Шаг 1: Преобразование строк в числа с обработкой ошибок
        for (String str : data) {
            try {
                // Убираем лишние пробелы перед парсингом
                int num = Integer.parseInt(str.trim());
                numbers.add(num);
            } catch (NumberFormatException e) {
                System.err.println("Ошибка преобразования строки в число: '" + str + "', пропускаем.");
                // Продолжаем обработку остальных строк
            }
        }

        // Шаг 2: Вызов метода обработки данных по варианту
        List<Integer> processedNumbers = processVariant2(numbers);

        // Шаг 3: Преобразование результата обратно в строки
        String[] resultStrings = new String[processedNumbers.size()];
        for (int i = 0; i < processedNumbers.size(); i++) {
            resultStrings[i] = String.valueOf(processedNumbers.get(i));
        }

        // Шаг 4: Возврат результата
        return resultStrings;
    }
}