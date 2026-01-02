import java.util.Scanner;

public class RangePrinter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int first = scanner.nextInt();

        System.out.print("Enter second number: ");
        int second = scanner.nextInt();

        int start = Math.min(first, second);
        int end = Math.max(first, second);

        for (int i = start + 1; i < end; i++) {
          if (i % 2 == 0){
        System.out.println(i);
    }
 }

        scanner.close();
    }
}

