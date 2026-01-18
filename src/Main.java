import java.util.Scanner;

public class Main {



    public static void main(String[] args) {


            System.out.println("Hello and welcome!");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the text: ");
        String text = sc.nextLine();

        System.out.print("Enter the pattern: ");
        String pattern = sc.nextLine();

        Naive.search(text, pattern);

        sc.close();
    }
}
