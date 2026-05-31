import java.util.Scanner;

// Parent class
class Numbers {
    double a, b;

    void getData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        a = sc.nextDouble();

        System.out.print("Enter second number: ");
        b = sc.nextDouble();
    }
}

// Child class
class Calculator extends Numbers {

    void add() {
        System.out.println("Addition = " + (a + b));
    }

    void subtract() {
        System.out.println("Subtraction = " + (a - b));
    }

    void multiply() {
        System.out.println("Multiplication = " + (a * b));
    }

    void divide() {
        if (b != 0)
            System.out.println("Division = " + (a / b));
        else
            System.out.println("Cannot divide by zero!");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        c.getData();   // inherited method

        c.add();
        c.subtract();
        c.multiply();
        c.divide();
    }
}