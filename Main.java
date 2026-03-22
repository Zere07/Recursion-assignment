import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println(gcd(32, 48));
    }

    // Task 1
    public static void printDigits(int n) {
        if (n < 10) {
            System.out.println(n);
            return;
        }
        printDigits(n / 10);
        System.out.println(n % 10);
    }

    // Task 2
    public static double getAverage(int n, int count) {
        if (n == 0) return 0;
        double current = scanner.nextDouble();
        return (current + getAverage(n - 1, count)) / (n == count ? count : 1.0);
    }

    // Task 3
    public static String isPrime(int n, int divisor) {
        if (n <= 2) return (n == 2) ? "Prime" : "Composite";
        if (n % divisor == 0) return "Composite";
        if (divisor * divisor > n) return "Prime";
        return isPrime(n, divisor + 1);
    }

    // Task 4
    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    // Task 5
    public static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Task 6
    public static int power(int a, int n) {
        if (n == 0) return 1;
        return a * power(a, n - 1);
    }

    // Task 7
    public static void reverseOutput(int n) {
        if (n == 0) return;
        int current = scanner.nextInt();
        reverseOutput(n - 1);
        System.out.print(current + " ");
    }

    // Task 8
    public static String isAllDigits(String s) {
        if (s.isEmpty()) return "Yes";
        if (!Character.isDigit(s.charAt(0))) return "No";
        return isAllDigits(s.substring(1));
    }

    // Task 9
    public static int countChars(String s) {
        if (s.isEmpty()) return 0;
        return 1 + countChars(s.substring(1));
    }

    // Task 10
    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}