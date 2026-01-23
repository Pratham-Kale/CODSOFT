import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("💱 Currency Converter");

        System.out.print("Enter base currency (USD, INR, EUR): ");
        String base = sc.next().toUpperCase();

        System.out.print("Enter target currency: ");
        String target = sc.next().toUpperCase();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        double rate = getRate(base, target);

        if (rate == -1) {
            System.out.println("❌ Currency conversion not supported.");
        } else {
            double result = amount * rate;
            System.out.println("\n✅ Converted Amount:");
            System.out.println(amount + " " + base + " = " + result + " " + target);
        }

        sc.close();
    }

    // Fixed exchange rates (demo purpose)
    private static double getRate(String base, String target) {

        if (base.equals("USD") && target.equals("INR")) return 83.2;
        if (base.equals("INR") && target.equals("USD")) return 0.012;
        if (base.equals("USD") && target.equals("EUR")) return 0.92;
        if (base.equals("EUR") && target.equals("USD")) return 1.08;
        if (base.equals("INR") && target.equals("EUR")) return 0.011;
        if (base.equals("EUR") && target.equals("INR")) return 90.5;

        return -1;
    }
}
