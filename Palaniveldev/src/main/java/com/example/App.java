package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("Welcome to the Maven Demo Project!");

        Calculator calc = new Calculator();
        int a = 10, b = 5;

        System.out.println("Addition: " + calc.add(a, b));
        System.out.println("Subtraction: " + calc.subtract(a, b));
        System.out.println("Multiplication: " + calc.multiply(a, b));
        System.out.println("Division: " + calc.divide(a, b));
    }
}
