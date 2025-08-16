import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Ededi daxil edin:");
        int a = input.nextInt();
        if (a % 2 == 0) {
            System.out.println("Eded cut ededdir!");

        } else {
            System.out.println("Eded tek ededdir!");
        }

    }
}
