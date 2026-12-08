package w9;

public class Tugas3 {
    
    static double fahrenheit(double c) {
        return (9.0 / 5.0) * c + 32;
    }
    static double kelvin(double c) {
        return c + 273.15;
    }
    static double reamur(double c) {
        return (4.0 / 5.0) * c;
    }
    public static void main(String[] args) {
        double celcius = 36.64;

        System.out.println("Suhu Celcius: " + celcius);
        System.out.println("Fahrenheit: " + fahrenheit(celcius));
        System.out.println("Kelvin: " + kelvin(celcius));
        System.out.println("Reamur: " + reamur(celcius));
    }
}