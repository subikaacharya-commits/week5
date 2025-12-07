import java.util.Scanner;

/**
 * Write a description of class FixedDepositNIB here.
 *
 * @author (Subika)
 * @version (v1.0)
 */
public class FixedDepositNIB
{
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double feeRate = 0.005; 
        boolean continueFD = true;

        while (continueFD) {

            System.out.print("Enter deposit amount: Rs. ");
            double P = sc.nextDouble();

            if (P < 1000) {
                System.out.println("Minimum deposit is Rs. 1000");
                continue;
            }

            System.out.print("Enter annual interest rate: ");
            double annualRate = sc.nextDouble();

            if (annualRate < 8 || annualRate > 12) {
                System.out.println("Interest rate must be between 8% and 12%");
                continue;
            }

            System.out.print("Enter duration in years: ");
            int years = sc.nextInt();

            if (years < 1 || years > 5) {
                System.out.println("Duration must be between 1 and 5 years");
                continue;
            }

            // Calculations
            double monthlyRate = annualRate / 100 / 12;  // annual → monthly
            int months = years * 12;

            double A = P * Math.pow(1 + monthlyRate, months); // compound interest A=P(1+r)^n
            double fee = A * feeRate; // processing fee
            double finalAmount = A - fee;
            
            System.out.println("\n----- FD Summary -----");
            System.out.println("Principal Amount: Rs. " + P);
            System.out.println("Interest Rate (per year): " + annualRate + "%");
            System.out.println("Time Period: " + years + " years and " + months + " months");
            System.out.println("Total Amount Before Fee: Rs. " + A);
            System.out.println("Processing Fee (0.5%): Rs. " + fee);
            System.out.println("Final Amount You Will Get: Rs. " + finalAmount);
            System.out.println("----------------------\n");


            
            System.out.print("Do you want to calculate another FD? (yes/no): ");
            sc.nextLine(); 
            String choice = sc.nextLine();

            if (!choice.equalsIgnoreCase("yes")) {
                continueFD = false;
            }
        }

        System.out.println("Thank you for using NIB FD Calculator!");
    }
}
