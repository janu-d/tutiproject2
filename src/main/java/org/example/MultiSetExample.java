package org.example;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Multiset;

public class MultiSetExample {
    public static void main(String[] args) {
        Multiset<String> multiset = HashMultiset.create();
        multiset.add("apple");
        multiset.add("banana");
        multiset.add("apple");
        multiset.add("apple");
        multiset.add("orange");

        System.out.println("Multiset elements: " + multiset);
        System.out.println("Count of 'apple': " + multiset.count("apple"));
    }
}
