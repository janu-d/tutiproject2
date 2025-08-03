package org.example;

import com.google.common.collect.ImmutableList;

public class ImmutablesInGuava {
    public static void main(String[] args) {
        ImmutableList<String> list = ImmutableList.of("Hello", "Hi", "Welcome");
        System.out.println("Greetings list: " + list);
    }
}
