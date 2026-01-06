package com.example.hashmap;

import java.util.ArrayList;
import java.util.List;

public class Node {
    int key;
    List<Integer> values;
    Node next;

    Node(int key, int value) {
        this.key = key;
        this.values = new ArrayList<>();
        this.values.add(value);
        this.next = null;
    }
}
