import java.util.Scanner;

public class Fermat {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a: ");
        int a = in.nextInt();
        System.out.print("Enter b: ");
        int b = in.nextInt();
        System.out.print("Enter c: ");
        int c = in.nextInt();
        System.out.print("Enter n: ");
        int n = in.nextInt();
        checkFermat(a, b, c, n);
    }
    
    public static void checkFermat(int a, int b, int c, int n) {
        if (n > 2 && Math.pow(a, n) + Math.pow(b, n) == Math.pow(c, n)) {
            System.out.println("Holy smokers Fermat is gigidty worng");
        } else {
            System.out.println("No that DOES NOT work L bozo.");
        }
    }
}
