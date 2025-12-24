package com.zwh.demo;

import java.io.IOException;
import java.util.ArrayList;

public class ParallelPrint {
    public static void main(String[] args) throws IOException {
        // 1.创建list
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < 100; ++i) {
            arrayList.add(i + "");
        }
        arrayList.parallelStream().forEach(e -> System.out.println(Thread.currentThread().getName() + " " + e));
    }
}