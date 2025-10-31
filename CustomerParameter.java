import java.util.Scanner;

public class CustomerParameter {
    private String customerNo;
    private String customerName;
    private double lastMonthReading;
    private double presentMonthReading;
    private String contractType;
    private double amount;

    public void getUnit() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Customer Number: ");
        customerNo = sc.nextLine();
        System.out.print("Enter Customer Name: ");
        customerName = sc.nextLine();
        System.out.print("Enter Contract Type (House/Industrial): ");
        contractType = sc.nextLine().trim();
        System.out.print("Enter Last Month Reading: ");
        lastMonthReading = sc.nextDouble();
        System.out.print("Enter Present Month Reading: ");
        presentMonthReading = sc.nextDouble();
    }

    private void process() {
        double units = presentMonthReading - lastMonthReading;

        if (contractType.equalsIgnoreCase("House")) {
            if (units <= 100) amount = units * 50;
            else if (units <= 200) amount = (100 * 50) + ((units - 100) * 75);
            else if (units <= 300) amount = (100 * 50) + (100 * 75) + ((units - 200) * 80);
            else amount = (100 * 50) + (100 * 75) + (100 * 80) + ((units - 300) * 100);
        } else if (contractType.equalsIgnoreCase("Industrial")) {
            if (units <= 100) amount = units * 60;
            else if (units <= 200) amount = (100 * 60) + ((units - 100) * 80);
            else if (units <= 300) amount = (100 * 60) + (100 * 80) + ((units - 200) * 90);
            else amount = (100 * 60) + (100 * 80) + (100 * 90) + ((units - 300) * 120);
        } else {
            System.out.println("Invalid contract type entered!");
            amount = 0;
        }
    }

    public void printBill() {
        process();
        double units = presentMonthReading - lastMonthReading;
        System.out.println("\n===== ENEO ELECTRICITY BILL =====");
        System.out.println("Customer No: " + customerNo);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Contract Type: " + contractType);
        System.out.println("Units Consumed: " + units);
        System.out.println("Amount to Pay: " + amount + " FCFA");
        System.out.println("=================================");
    }
}