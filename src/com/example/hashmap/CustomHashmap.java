package com.example.hashmap;

public class CustomHashmap {
    private final int CAPACITY = 8;
    private Node[] buckets;

    public CustomHashmap(){
        buckets = new Node[CAPACITY];
    }

    private int getIndex(int key){
        return Math.abs(key) % CAPACITY;
    }

    public void put(int key, int value){
        int index = getIndex(key);
        Node head = buckets[index];

        while(head != null){
            if(head.key == key){
                head.values.add(value);
                return;
            }
            head = head.next;
        }
        Node newNode = new Node(key,value);
        newNode.next = buckets[index];
        buckets[index] = newNode;
    }

    public void display(){
        for(int i=0 ; i< CAPACITY; i++){
            Node head = buckets[i];
            if(head!=null){
                System.out.println("Bucket "+ i + "->");
                while(head !=null){
                    System.out.println(head.key + ":" + head.values + " ");
                    head = head.next;
                }
                System.out.println();
            }
        }
    }
}
