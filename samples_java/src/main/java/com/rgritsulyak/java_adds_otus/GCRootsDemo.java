package com.rgritsulyak.java_adds_otus;

import java.util.ArrayList;
import java.util.List;

public class GCRootsDemo {

    // 1. Static Variable
    // Объект "Static Cache" будет жить, пока загружен класс GCRootsDemo
    private static List<String> cache = new ArrayList<>();

    public void runDemo() {
        // 2. Local Variable (Stack Local)
        // Объект "Local Data" — корень, пока выполняется этот метод
        Object localData = new Object();

        // 3. Active Thread
        // Поток — это GC Root. Объект внутри Runnable не будет удален, пока поток бежит
        new Thread(() -> {
            try {
                Thread.sleep(10000);
                System.out.println("Поток еще живет");
            } catch (InterruptedException e) {}
        }).start();

        // nativeMethod();
    }

    // 4. JNI Reference
    // Объект, переданный или созданный в native-методе, становится JNI-корнем
    // public native void nativeMethod();
}