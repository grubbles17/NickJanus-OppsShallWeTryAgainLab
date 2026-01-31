package org.example;
import java.util.Scanner;

public class App {

    public static final Scanner scanner = new Scanner(System.in);

    public static int getInput(String prompt, String error, String e, int min, int max) {
        // Implement your function here
        int numberInput;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNext()) {
                numberInput = scanner.nextInt();
                if (numberInput >= min && numberInput <= max) {
                    return numberInput; 
                } else {
                    System.out.println(error);
                }
            } else {
                scanner.next(); 
            }
        }
    }

    public static void main(String[] args) {
        // Test your function here in a driver program
        int validNumberInputTest = getInput(
                "Enter the value: ",
                "Please enter a proper value...",
                " ",
                1,
                110
        );
        System.out.println("You entered: " + validNumberInputTest);
    }
}
