import java.util.Scanner;

public class Converter {

    // Method to convert meters to feet and inches
    public static String metersToFeetAndInches(double meters) {
        final double METERS_TO_INCHES = 39.37; // 1 meter = 39.37 inches
        final double INCHES_IN_A_FOOT = 12.0;  // 1 foot = 12 inches

        // Convert meters to total inches
        double totalInches = meters * METERS_TO_INCHES;

        // Calculate feet and inches
        int feet = (int) (totalInches / INCHES_IN_A_FOOT); // Get the integer feet
        double inches = totalInches % INCHES_IN_A_FOOT;    // Remaining inches

        // Format the result as "feet' inches\""
        return String.format("%d' %.2f\"", feet, inches);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter a distance in meters
        System.out.print("Enter distance in Meters : ");
        double meters = scanner.nextDouble();

        // Call the metersToFeetAndInches method
        String feetAndInches = metersToFeetAndInches(meters);

        // Display the output
        System.out.printf("%.2f meters is : %s\n", meters, feetAndInches);
    }
}
