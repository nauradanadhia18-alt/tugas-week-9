package w9;

public class Tugas1 {
    
    static double luas(double panjang, double lebar) {
        return panjang * lebar;
    }
    static double keliling(double panjang, double lebar) {
        return 2 * (panjang + lebar);
    }
    public static void main(String[] args) {
        double p = 10;
        double l = 5;

        System.out.println("Panjang: " + p);
        System.out.println("Lebar: " + l);
        System.out.println("Luas: " + luas(p, l));
        System.out.println("Keliling: " + keliling(p, l));
    }
}


