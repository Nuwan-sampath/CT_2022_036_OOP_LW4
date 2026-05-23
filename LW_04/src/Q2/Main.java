package Q2;

import Q1.Temperature;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double inputFahrenheit = scanner.nextDouble();


        Temperature temp = new Temperature();


        temp.setFahrenheit(inputFahrenheit);


        System.out.printf("Equivalent temperature in Celsius: %.2f°C\n", temp.toCelsius());

        scanner.close();
    }
}