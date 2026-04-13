package org.example;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Класс для сравнения производительности ArrayList и LinkedList.
 * Проводит замеры времени для операций add, get и remove.
 */
public class App {

    private static final int COUNT = 10000; // Количество повторений

    public static void main(String[] args) {
        System.out.println("Сравнение производительности списков (" + COUNT + " итераций)");
        System.out.println("------------------------------------------------------------------");
        System.out.printf("%-10s | %-15s | %-15s | %-10s%n", "Метод", "ArrayList (мс)", "LinkedList (мс)", "Кол-во");
        System.out.println("------------------------------------------------------------------");

        comparePerformance("add");
        comparePerformance("get");
        comparePerformance("delete");
    }

    /**
     * Сравнивает время выполнения конкретного метода для двух типов списков.
     * @param method название метода (add, get, delete)
     */
    private static void comparePerformance(String method) {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        // Подготовка данных (наполняем списки перед тестами get и delete)
        if (!method.equals("add")) {
            for (int i = 0; i < COUNT; i++) {
                arrayList.add(i);
                linkedList.add(i);
            }
        }

        long timeArray = 0;
        long timeLinked = 0;

        switch (method) {
            case "add" -> {
                timeArray = measureTime(() -> {
                    for (int i = 0; i < COUNT; i++) arrayList.add(i);
                });
                timeLinked = measureTime(() -> {
                    for (int i = 0; i < COUNT; i++) linkedList.add(i);
                });
            }
            case "get" -> {
                timeArray = measureTime(() -> {
                    for (int i = 0; i < COUNT; i++) arrayList.get(i);
                });
                timeLinked = measureTime(() -> {
                    for (int i = 0; i < COUNT; i++) linkedList.get(i);
                });
            }
            case "delete" -> {
                timeArray = measureTime(() -> {
                    for (int i = 0; i < COUNT; i++) arrayList.remove(0);
                });
                timeLinked = measureTime(() -> {
                    for (int i = 0; i < COUNT; i++) linkedList.remove(0);
                });
            }
        }

        System.out.printf("%-10s | %-15d | %-15d | %-10d%n", method, timeArray, timeLinked, COUNT);
    }

    /**
     * Вспомогательный метод для замера времени выполнения блока кода.
     */
    private static long measureTime(Runnable task) {
        long start = System.nanoTime();
        task.run();
        return (System.nanoTime() - start) / 1_000_000; // Переводим в миллисекунды
    }
}