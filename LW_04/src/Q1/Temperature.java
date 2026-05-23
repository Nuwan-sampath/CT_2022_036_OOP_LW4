package Q1;
// Question 01 ------------------------------------------------------------------------------------------
public class Temperature {

    private double celsius;


    public Temperature() {
        this.celsius = 0.0;
    }


    public Temperature(double celsius) {
        this.celsius = celsius;
    }


    public double toCelsius() {
        return this.celsius;
    }


    public double toFahrenheit() {
        return (this.celsius * 9 / 5) + 32;
    }


    public void setCelsius(double celsius) {
        this.celsius = celsius;
    }


    public void setFahrenheit(double fahrenheit) {
        this.celsius = (fahrenheit - 32) * 5 / 9;
    }
}



