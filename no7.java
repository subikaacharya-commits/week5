import java.util.Scanner;

/**
 * Write a description of class no7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class no7
{public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean running = true; 

        while (running) {
            System.out.println("Enter first number: ");
            double num1 = sc.nextDouble();
            System.out.println("Enter second number: ");
            double num2 = sc.nextDouble();
            System.out.println("Choose operation (+, -, *, /): ");
            char op = sc.next().charAt(0);
            double result = 0;
            if (op == '+') {
                result = num1 + num2;
                System.out.println("Result = " + result);
            } 
            else if (op == '-') {
                result = num1 - num2;
                System.out.println("Result = " + result);
            } 
            else if (op == '*') {
                result = num1 * num2;
                System.out.println("Result = " + result);
            } 
            else if (op == '/') {
                if (num2 == 0) {
                    System.out.println("Cannot divide by zero!");
                } else {
                    result = num1 / num2;
                    System.out.println("Result = " + result);
                }
            } 
            else {
                System.out.println("Invalid operation!");
            }
            System.out.println("Do you want to continue? (y/n): ");
            char choice = sc.next().charAt(0);
            if (choice == 'n' || choice == 'N') {
                running = false;
                System.out.println("Program Ended.");
            }
            System.out.println();
}}}