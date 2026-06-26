import java.util.Scanner;

public class EMICalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Loan Amount: ");
        double loanAmount = sc.nextDouble();

        System.out.print("Enter Annual Interest Rate (%): ");
        double annualRate = sc.nextDouble();

        System.out.print("Enter Loan Tenure (Years): ");
        int years = sc.nextInt();

        double monthlyRate = annualRate / (12 * 100);
        int months = years * 12;

        double emi = (loanAmount * monthlyRate * Math.pow(1 + monthlyRate, months))
                / (Math.pow(1 + monthlyRate, months) - 1);

        double totalPayment = emi * months;
        double totalInterest = totalPayment - loanAmount;

        System.out.println("\n------ EMI DETAILS ------");
        System.out.printf("Monthly EMI      : %.2f%n", emi);
        System.out.printf("Total Payment    : %.2f%n", totalPayment);
        System.out.printf("Total Interest   : %.2f%n", totalInterest);

        sc.close();
    }
}
