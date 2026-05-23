package Q1;

import Q3.Circle;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Question 01 is Starting from here

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double inputCelsius = scanner.nextDouble();


        Temperature temp = new Temperature(inputCelsius);


        System.out.printf("Equivalent temperature in Fahrenheit: %.2f°F\n", temp.toFahrenheit());


            // Question 03 is Starting from here


        System.out.print("Enter the radius of the inner circle (ri): ");
        double ri = scanner.nextDouble();

        System.out.print("Enter the radius of the outer circle (ro): ");
        double ro = scanner.nextDouble();

        // Creating two Circle objects
        Circle innerCircle = new Circle(ri);
        Circle outerCircle = new Circle(ro);

        // Calculating the shaded area (outer area - inner area)
        double shadedArea = outerCircle.computeArea() - innerCircle.computeArea();

        System.out.printf("The area of the circular shaded region is: %.4f\n", shadedArea);


        scanner.close();

    }
}