import java.util.Scanner;

public class Quadratic {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double a, b, c;

        System.out.print("Enter a: ");
        if (!in.hasNextDouble()) {
            System.out.println("Invalid input. 'a' must be a number.");
            return;
        }
        a = in.nextDouble();

        System.out.print("Enter b: ");
        if (!in.hasNextDouble()) {
            System.out.println("Invalid input. 'b' must be a number.");
            return;
        }
        b = in.nextDouble();

        System.out.print("Enter c: ");
        if (!in.hasNextDouble()) {
            System.out.println("Invalid input. 'c' must be a number.");
            return;
        }
        c = in.nextDouble();

        if (a == 0) {
            System.out.println("Not a quadratic equation. 'a' cannot be 0.");
            return;
        }

        double discriminant = b * b - 4 * a * c;

        if (discriminant < 0) {
            System.out.println("No real solutions.");
        } else if (discriminant == 0) {
            double root = -b / (2 * a);
            System.out.println("One solution: x = " + root);
        } else {
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.println("Two solutions: x1 = " + root1 + ", x2 = " + root2);
        }
    }
}
