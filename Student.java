import java.util.InputMismatchException;
import java.util.Scanner;

public class Student{
    public static void main(String[] args) {
        String[] students = {"ABC", "BCE", null, "CDA"};
        Scanner sc = new Scanner(System.in);

        try {
            int index = sc.nextInt();

            System.out.println("Students name: " + students[index]);
            System.out.println("Number of letter: " + students[index].length());

        } catch (InputMismatchException e) {
            System.out.println("Only integer allow");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("No index");

        } catch (NullPointerException e) {
            System.out.println("Empty index");

        } finally {
            System.out.println("Lookup finished");
        }
    }
}
