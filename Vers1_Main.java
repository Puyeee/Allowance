import java.time.LocalDate;          // For handling dates
import java.time.temporal.ChronoUnit; // For calculating days between dates
import java.util.Scanner;             // For user input

// Calc interface - defines method for computing allowance
interface Calc {     
    double calc(double da);    // da = daily allowance
}

// Daily allowance implementation - calculates total until April 30
class Daily implements Calc {

    @Override
    public double calc(double da) {
        LocalDate now = LocalDate.now();           // Get current date
        LocalDate endApr = LocalDate.of(now.getYear(), 4, 30);  // April 30 this year

        // If April 30 already passed, use next year's April 30
        if (now.isAfter(endApr)) {
            endApr = LocalDate.of(now.getYear() + 1, 4, 30);
        }

        long days = ChronoUnit.DAYS.between(now, endApr);  // Calculate days remaining

        return da * days;    // Return total: daily allowance × days left
    }
}

public class Vers1_Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);  // Create scanner for input

        System.out.print("Enter your daily allowance: ");
        double da = scanner.nextDouble();   // da = daily allowance input

        Daily calculator = new Daily();      // Create calculator instance
        double total = calculator.calc(da);  // Calculate total allowance

        System.out.println("Total allowance until April 30: " + total);

        scanner.close();   // Close scanner to prevent resource leak
    }
}
