package main.java.Assignment4;

import java.util.ArrayList;
import java.util.Scanner;

public class Reverse {

    // Method to print the actual name
    public static void printActualName(ArrayList<String> nameParts) {
        for (String part : nameParts) {
            System.out.print(part + " ");
        }
        System.out.println(); // new line
    }

    // Method to print the reversed name
    public static void printReversedName(ArrayList<String> nameParts) {
        for (int i = nameParts.size() - 1; i >= 0; i--) {
            System.out.print(nameParts.get(i) + " ");
        }
        System.out.println(); // new line
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input from user
        System.out.print("Enter your full name: ");
        String input = scanner.nextLine();

        // Split name into parts
        String[] parts = input.split(" ");
        ArrayList<String> nameParts = new ArrayList<>();

        for (String part : parts) {
            nameParts.add(part);
        }

        // Output
        System.out.print("Actual Name = ");
        printActualName(nameParts);

        System.out.print("Reversed Name = ");
        printReversedName(nameParts);

        scanner.close();
    }
}

