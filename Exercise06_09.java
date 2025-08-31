public class Exercise06_09 {

    /** Convert from feet to meters */
    public static double footToMeter(double foot) {
        return 0.305 * foot;
    }

    /** Convert from meters to feet */
    public static double meterToFoot(double meter) {
        return 3.279 * meter;
    }

    public static void main(String[] args) {
        // Table header
        System.out.printf("%-10s%-12s | %-10s%-12s%n", "Feet", "Meters", "Meters", "Feet");
        System.out.println("----------------------------------------------------------");

        // Print rows: feet 1..10, meters 20..65 step 5
        for (int feet = 1, meters = 20; feet <= 10; feet++, meters += 5) {
            double metersVal = footToMeter(feet);
            double feetVal = meterToFoot(meters);
            System.out.printf("%-10d%-12.3f | %-10d%-12.3f%n", feet, metersVal, meters, feetVal);
        }
    }
}
