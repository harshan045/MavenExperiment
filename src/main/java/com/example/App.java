
package com.example;

import java.util.Scanner;

public class App {

    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int firstNumber = scanner.nextInt();

        System.out.print("Enter the second number: ");
        int secondNumber = scanner.nextInt();

        int sum = add(firstNumber, secondNumber);
        System.out.println("Sum: " + sum);

        scanner.close();
    }
}
