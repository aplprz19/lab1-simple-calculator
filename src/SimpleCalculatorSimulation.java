import java.util.Scanner;

public class SimpleCalculatorSimulation {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);

        double result = 0;
        char operator = '+';

        System.out.println("Simple Calculator Simulator: \nPlease type number and operator individually. (Type 'exit' to quit).");

        while (true) {
            System.out.print("Input: ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            if (input.equals("+") || input.equals("-") || input.equals("*") || input.equals("/")) {

                operator = input.charAt(0);
                System.out.println("Output: " + result);

            } else {
                double number = Double.parseDouble(input);

                if (operator == '+') {
                    result = result + number;
                } else if (operator == '-') {
                    result = result - number;
                } else if (operator == '*') {
                    result = result * number;
                } else if (operator == '/') {
                    if (number !=0) {
                        result = result / number;
                    } else {
                        System.out.println("Cannot divide by zero.");
                    }
                }

                System.out.println("Output: " + result);
            }
        }

        scanner.close();
        System.out.println("Calculator Simulator exited.");
    }
}
