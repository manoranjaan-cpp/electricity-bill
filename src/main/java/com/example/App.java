package com.example;

public class App {

    // Calculate bill based on units
    public static double calculateBill(int units) {
        if (units <= 100) {
            return units * 2;
        } else if (units <= 200) {
            return (100 * 2) + (units - 100) * 3;
        } else {
            return (100 * 2) + (100 * 3) + (units - 200) * 5;
        }
    }

    public static void main(String[] args) {
        System.out.println(calculateBill(250));
    }
}