import java.util.Scanner;

public class Converter {

    // Method to convert meters to feet and inches
    public static String metersToFeetAndInches(double meters) {
        final double METERS_TO_INCHES = 39.37; // 1 meter = 39.37 inches
        final double INCHES_IN_A_FOOT = 12.0;  // 1 foot = 12 inches

        // Convert meters to total inches
        double totalInches = meters * METERS_TO_INCHES;

        // Calculate feet and inches
        int feet = (int) (totalInches / INCHES_IN_A_FOOT);
        double inches = totalInches % INCHES_IN_A_FOOT;    // Remaining inches
        return String.format("%d' %.2f\"", feet, inches);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter distance in Meters : ");
        double meters = scanner.nextDouble();

        String feetAndInches = metersToFeetAndInches(meters);

        System.out.printf("%.2f meters is : %s\n", meters, feetAndInches);
    }
}
