package org.example;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;

public class SplitJoinGuava {
    public static void main(String[] args) {
        String joined = Joiner.on("-").join("one", "two", "three");
        System.out.println("Joined: " + joined);

        Iterable<String> split = Splitter.on("-").split("one-two-three");
        System.out.println("Split: ");
        for (String part : split) {
            System.out.println(part);
        }
    }
}
