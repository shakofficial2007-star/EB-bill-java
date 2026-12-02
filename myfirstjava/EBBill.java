
import java.util.Scanner;

public class EBBill {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double bill = 0;
        int units;

        System.out.println("================================");
        System.out.println("     TAMIL NADU EB BILL");
        System.out.println("================================");

        System.out.print("Enter Consumer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Consumer Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Units Consumed (2 Months): ");
        units = sc.nextInt();

        if (units < 0) {
            System.out.println("Invalid Units!");
            sc.close();
            return;
        }

        // Tamil Nadu Domestic Tariff Calculation

        if (units <= 500) {

            if (units > 200) {
                bill += (units - 200) * 4.70;
            }

            if (units > 400) {
                bill += 0; // Already calculated above
            }

        } else {

            bill = 100 * 4.70;

            if (units > 400) {
                bill += 100 * 6.30;
            }

            if (units > 500) {
                bill += Math.min(units - 500, 100) * 8.40;
            }

            if (units > 600) {
                bill += Math.min(units - 600, 200) * 9.45;
            }

            if (units > 800) {
                bill += Math.min(units - 800, 200) * 10.50;
            }

            if (units > 1000) {
                bill += (units - 1000) * 11.55;
            }
        }

        System.out.println("\n================================");
        System.out.println("          EB BILL");
        System.out.println("================================");

        System.out.println("Consumer Name   : " + name);
        System.out.println("Consumer Number : " + number);
        System.out.println("Units Consumed  : " + units);

        System.out.println("--------------------------------");
        System.out.printf("Total EB Amount : Rs. %.2f%n", bill);
        System.out.println("================================");

        sc.close();
    }
}
