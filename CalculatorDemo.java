import java.util.Scanner;

interface Operation {
    double apply(double a, double b);   // abstract method

    default String describe() {         // default method
        return "Performs an operation on two numbers";
    }
}

class Add implements Operation {
    public double apply(double a, double b) { return a + b; }
}

class Subtract implements Operation {
    public double apply(double a, double b) { return a - b; }
}

class Multiply implements Operation {
    public double apply(double a, double b) { return a * b; }
}

class Divide implements Operation {
    public double apply(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    @Override
    public String describe() {          // overrides the default
        return "Divides first number by second (second cannot be 0)";
    }
}

public class CalculatorDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        Operation[] operations = { new Add(), new Subtract(), new Multiply(), new Divide() };

        for (Operation op : operations) {
            String name = op.getClass().getSimpleName();
            System.out.println("\n" + name + ": " + op.describe());
            try {
                System.out.println("Result = " + op.apply(a, b));
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }
}
