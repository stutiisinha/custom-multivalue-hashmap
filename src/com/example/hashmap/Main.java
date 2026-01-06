package com.example.hashmap;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        CustomHashmap map = new CustomHashmap();

        System.out.println("Enter number of entries: ");
        int n = sc.nextInt();

        for(int i = 0; i<n; i++){
            System.out.println("Enter key(int): ");
            int key = sc.nextInt();

            System.out.println("Enter value (int): ");
            int value = sc.nextInt();

            map.put(key,value);
        }

        System.out.println("\n Final HashMap structure: ");
        map.display();
    }
}
