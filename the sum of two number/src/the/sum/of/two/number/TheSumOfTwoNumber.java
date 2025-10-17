/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
 package the.sum.of.two.number;

import java.util.Scanner;

public class TheSumOfTwoNumber {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask user for two numbers
        System.out.print("Enter the first number: ");
        int num1 = input.nextInt();

        System.out.print("Enter the second number: ");
        int num2 = input.nextInt();

        // Calculate sum
        int sum = num1 + num2;

        // Display result
        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + sum);
    }
}
