package Q3;

public class Circle {
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Mutator to set radius
    public void setRadius(double radius) {
        this.radius = radius;
    }

    // Method to compute area
    public double computeArea() {
        return Math.PI * radius * radius;
    }

    // Method to compute circumference
    public double computeCircumference() {
        return 2 * Math.PI * radius;
    }
}