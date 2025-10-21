// Java program to find numbers dividable by 3

package com.numbers;

import java.util.ArrayList;
import java.util.List;

// Main class
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating a list for storing integers
        List<Integer> list = new ArrayList<>();

        // Adding elements to the list
        for (int index = 0; index < 1000000; index++) {

            list.add(index);

        }

        // Checking if elements of the list are dividable by 3
        for (int index = 0; index < list.size(); index++) {

            // Creating variable to store element of the list
            int number = list.get(index);

            // Condition
            if (number % 3 == 0) {

                // Printing result to console
                System.out.println(number + " is dividable by 3.");

            } else {

                // Printing result to console
                System.out.println(number + " is not dividable by 3.");

            }
        }
    }
}