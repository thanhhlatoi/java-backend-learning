public class Main {
    public static void main(String[] args) {
        String name = "Java Backend Learner";
        int year = 2026;
        int javaVersion = 8;

        System.out.println("Hello " + name);
        System.out.println("Year: " + year);
        System.out.println("Java version: " + javaVersion);

        int number = 10;
        if (isEven(number)) {
            System.out.println(number + " is even");
        } else {
            System.out.println(number + " is odd");
        }

        int sum = sumFromOneToN(100);
        System.out.println("Sum from 1 to 100 = " + sum);
    }

    private static boolean isEven(int number) {
        return number % 2 == 0;
    }

    private static int sumFromOneToN(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }
}
