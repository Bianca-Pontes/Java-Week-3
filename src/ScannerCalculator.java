import java.util.Scanner;

public class ScannerCalculator {

    public static void main(String[] args)  {

        //Creating a Scanner object to read the user keyboard
        Scanner input = new Scanner(System.in);

        //Asking the user for their name
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        //Asking for two  integer number

        System.out.print("Enter your first whole number: ");
        int num1 = input.nextInt();

        System.out.print("Enter your second whole number: ");
        int num2 = input.nextInt();

        //Asking for a decimal number

        System.out.print("Enter a decimal number: ");
        double decimalNumber = input.nextDouble();

        //Asking the user a boolean value

        System.out.print("Enter a boolean value (True or False): ");
        boolean booleanValue = input.nextBoolean();


        //Working on calculations based on the input

        int sum = num1  + num2;
        int product = num1 * num2;
        double finalResult = decimalNumber * sum;

        // Displaying the results

        System.out.println("\n ----Results----- ");  // \n goes to the next line
        System.out.println("Name: " + name);
        System.out.println("First whole number: " + num1);
        System.out.println("Second whole number: " + num2);
        System.out.println("Decimal number: " + decimalNumber);
        System.out.println("Boolean value: " + booleanValue);

        System.out.println("Sum of two whole numbers: " + sum);
        System.out.println("Product of two whole numbers: " + product);
        System.out.println("Decimal multiplied by the sum: " + finalResult);

        //Closing the scanner

        input.close();


    }

}
