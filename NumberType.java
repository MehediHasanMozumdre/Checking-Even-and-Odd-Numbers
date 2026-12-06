import java.util.Scanner;

public class NumberType {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n;

        System.out.print("Give a number: ");
        n = input.nextInt();

        int remainder = n % 2;

        if (remainder == 0) {
            System.out.println("Even");
        }
        else {
            System.out.println("Odd");
        }

        input.close();
    }
}

