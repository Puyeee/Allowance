import java.util.Scanner;

// Interface for calculating semester allowance totals
interface SemAllowance {
    double compSemAllowance(double weekAllow);
}

// Interface for applying percentage increases to allowance
interface AllowIncrease {
    double applyInc(double amt);
}

// Tracks and calculates allowance across multiple semesters with periodic increases
class AllowTracker implements SemAllowance, AllowIncrease {

    private static final int WEEKS_SEM = 18;           // Number of weeks per semester
    private static final int TOTAL_SEMS = 6;           // Total semesters to track
    private static final double INC_RATE = 0.03;       // 3% increase rate applied every 2 semesters

    @Override
    // Calculates total allowance for a semester by multiplying weekly amount by weeks
    public double compSemAllowance(double weekAllow) {
        return weekAllow * WEEKS_SEM;
    }

    @Override
    // Applies 3% increase to the given amount
    public double applyInc(double amt) {
        return amt + (amt * INC_RATE);
    }

    // Loops through each semester, calculates totals, and applies increases
    public void trackAllowance(double weekAllow) {
        double curWeekAllow = weekAllow;

        for (int sem = 1; sem <= TOTAL_SEMS; sem++) {

            double semTotal = compSemAllowance(curWeekAllow);
            System.out.println("Semester " + sem + " Total Allowance: " + semTotal);

            // Apply 3% increase every 2 semesters
            if (sem % 2 == 0) {
                curWeekAllow = applyInc(curWeekAllow);
                System.out.println("Allowance increased by 3% for next semester.");
            }
        }
    }
}

// Entry point - takes user input and initializes allowance tracking
public class Vers2_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // Scanner to read user input

        System.out.print("Enter your weekly allowance: ");
        double weekAllow = sc.nextDouble();   // Stores the weekly allowance amount

        AllowTracker tracker = new AllowTracker();  // Creates tracker instance
        tracker.trackAllowance(weekAllow);         // Calculates and displays semester totals

        sc.close();  // Closes the scanner resource
    }
}
