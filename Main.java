import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scn.nextInt();

        if (num > 20) {
            System.out.println("Yes I'm Greater");
        } else if (num < 20) {
            System.out.println("Sorry I feel bad");
        } else {
            System.out.println("I'm equal to 20");
        }

        scn.close();
    }
}