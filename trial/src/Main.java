import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;

        System.out.print("Enter the item name: ");
        item = scanner.nextLine();

        System.out.println("how much does it cost?:");
        price = scanner.nextDouble();

        System.out.println("how many would you like ?:");
        quantity = scanner.nextInt();

        total = price  * quantity;

        System.out.println(" you have bought " + quantity + " " + item + "/s");



    }
}