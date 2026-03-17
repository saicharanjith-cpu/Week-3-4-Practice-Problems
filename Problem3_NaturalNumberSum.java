// Problem 3: Check for natural number and calculate sum of n natural numbers
// A Natural Number is a positive integer (1, 2, 3, etc.)
// Sum of n natural numbers = n * (n + 1) / 2
// I/P => number
// O/P => If natural number: "The sum of ___ natural numbers is ___"
//        If not: "The number ___ is not a natural number"

import java.util.Scanner;

class NaturalNumberSumCalculator {
    public static void main(String[] args) {
        // Create a Scanner object to take user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt the user to enter a number
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        
        // Check if the number is a natural number (positive integer)
        if (number > 0) {
            // Calculate sum of first n natural numbers
            int sum = number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
        
        // Close the scanner
        scanner.close();
    }
}
