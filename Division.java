import java.util.InputMismatchException;
import java.util.Scanner;

public class Division {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, n, index;

        try {
            a = sc.nextInt();
            b = sc.nextInt();
            n = sc.nextInt();
            index = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Only integer allow");
            return;
        }

        int[] arr = new int[n];

        try {
            arr[index] = a;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Empty index");
            return;
        }

        try {
            System.out.println("Result : " + (a / b));
            System.out.println("Stored value: " + arr[index]);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
    }
}
