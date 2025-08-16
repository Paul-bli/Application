// Activity to understand the use of finally

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // fixed variable name
        try {
            System.out.println("Enter two numbers:");
            int x = sc.nextInt();
            int y = sc.nextInt();
            int z = x / y;  // may throw ArithmeticException if y = 0
            System.out.println(x + " / " + y + " = " + z);
        } catch (ArithmeticException ex) {
            System.out.println("--- catch block ---");
            System.out.println(ex.toString());
        } finally {
            System.out.println("-- finally block --");
            System.out.println("Application Designed & Developed by");
            System.out.println("PAUL");
            sc.close();  // always closes Scanner
            System.out.println("-- DONE ---");
        }
    }
}
