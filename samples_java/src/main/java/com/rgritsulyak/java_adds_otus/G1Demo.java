package com.rgritsulyak.java_adds_otus;

import java.util.ArrayList;
import java.util.List;

public class G1Demo {

    // Класс для создания объектов, чтобы нагрузить память
    static class BigObject {
        // Массив для имитации данных (около 1KB)
        private byte[] data = new byte[1024];
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Starting G1 Demo...");
        List<BigObject> list = new ArrayList<>();

        // Цикл для накопления мусора и живых объектов
        for (int i = 0; i < 1000; i++) {
            // Добавляем 1000 объектов
            for (int j = 0; j < 1000; j++) {
                list.add(new BigObject());
            }

            // Имитируем работу приложения
            Thread.sleep(10);

            // Удаляем половину списка, чтобы создать мусор
            if (i % 2 == 0 && list.size() > 500) {
                System.out.println("Removing half of the list...");
                list.subList(0, list.size() / 2).clear();
                // Подсказываем GC, что можно собирать (необязательно)
                // System.gc(); // comment/uncomment (saved - uncommented)
            }
        }

        System.out.println("Demo finished.");
    }
}