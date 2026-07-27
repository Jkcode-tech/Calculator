import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n    -* Welcome to Calculator *-");
    }

    static void menu() {
        System.out.println("\nWhich operation would you like to perform?\n");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Exit\n");
        System.out.print("Enter choice: ");
    }

    static void addition(double num1, double num2) {
        double sum = num1 + num2;
        System.out.println(num1 + " + " + num2 + " = " + sum);
    }

    static void subtraction(double num1, double num2) {
        double sub = num1 - num2;
        System.out.println(num1 + " - " + num2 + " = " + sub);
    }

    static void multiplication(double num1, double num2) {
        double multi = num1 * num2;
        System.out.println(num1 + " * " + num2 + " = " + multi);
    }

    static void division(double num1, double num2) {
        if (num2 == 0) {
            System.out.println("Division failed, denominator cannot be zero.");
        } else {
            double div = num1 / num2;
            System.out.println(num1 + " / " + num2 + " = " + div);
        }
    }
}