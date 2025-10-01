import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter length of stick 1: ");
        double a = getValidLength(in);

        System.out.print("Enter length of stick 2: ");
        double b = getValidLength(in);

        System.out.print("Enter length of stick 3: ");
        double c = getValidLength(in);
        
        if (canFormTriangle(a, b, c)) {
            System.out.println(" Yes you CAN form a triangle with these lengths.");
        } else {
            System.out.println(" No you CANNOT form a triangle with these lengths.");
        }

        in.close();
    }

   
    public static double getValidLength(Scanner in) {
        while (true) {
            if (!in.hasNextDouble()) {
                System.err.println("Invalid input. Please enter a number.");
                in.next();
                continue;
            }
            double value = in.nextDouble();
            if (value <= 0) {
                System.err.println("Length must be greater than zero. Try again:");
                continue;
            }
            return value;
        }
    }

    public static boolean canFormTriangle(double a, double b, double c) {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }
}
