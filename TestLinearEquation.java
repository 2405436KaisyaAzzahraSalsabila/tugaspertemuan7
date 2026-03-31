import java.util.Scanner;

public class TestLinearEquation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai a, b, c, d, e, f: ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        double d = input.nextDouble();
        double e = input.nextDouble();
        double f = input.nextDouble();

        LinearEquation le = new LinearEquation();
        le.setValues(a, b, c, d, e, f);
        

        if (le.isSolvable()) {
            System.out.println("Solusinya adalah:");
            System.out.println("x: " + le.getX());
            System.out.println("y: " + le.getY());
        } else {
            System.out.println("Persamaan tidak memiliki solusi.");
        }
    }   
}
