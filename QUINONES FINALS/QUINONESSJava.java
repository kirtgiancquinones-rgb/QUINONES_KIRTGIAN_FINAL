/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quinones.java;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class QUINONESJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //START KO DIRE
        System.out.println("   CONSERVATION OF MECHANICAL ENERGY TRACK ANALYZER");
        System.out.println("   Model: E_total = m*g*h + (1/2)*m*v^2 (Frictionless Track)");

        double mass = readDouble(scanner, "enter object mass m in kg (e.g., 50.0): ");
        double h0 = readDouble(scanner, "enter initial height h0 in meters (e.g., 25.0): ");
        double v0 = readDouble(scanner, "enter initial speed v0 in m/s (e.g., 4.0): ");
        double g = readDouble(scanner, "nter gravity g in m/s^2 (Earth = 9.81): ");

        TrackEnergyAnalyzer analyzer = new TrackEnergyAnalyzer(mass, h0, v0, g);

        boolean running = true;
        while (running) {
            System.out.println("--CHOIES HERE!!--");
            System.out.println("1. display system energy summary");
            System.out.println("2. run elevation profile sweep (preset or custom heights)");
            System.out.println("3. evaluate energy & speed at a specific height h");
            System.out.println("4. update system parameters (m, h0, v0, g)");
            System.out.println("5. Exit");
            System.out.print("select an option (1-5): ");

            int choice = readInt(scanner);

            switch (choice) {
                case 1:
                    printSummary(analyzer);
                    break;
                case 2:
                    runSweepMenu(scanner, analyzer);
                    break;
                case 3:
                    double h = readDouble(scanner, "enter target height h (m): ");
                    evaluateSingleHeight(analyzer, h);
                    break;
                case 4:
                    double newMass = readDouble(scanner, "new mass m (kg): ");
                    double newH0 = readDouble(scanner, "new initial height h0 (m): ");
                    double newV0 = readDouble(scanner, "new initial speed v0 (m/s): ");
                    double newG = readDouble(scanner, "new gravity g (m/s^2): ");
                    analyzer.setMass(newMass);
                    analyzer.setInitialHeight(newH0);
                    analyzer.setInitialSpeed(newV0);
                    analyzer.setGravity(newG);
                    System.out.println("system parameters updated.");
                    break;
                case 5:
                    running = false;
                    System.out.println("exiting analyzer. Goodbye!");
                    break;
                default:
                    System.out.println("invalid option. Please choose between 1 and 5.");
            }
        }

        scanner.close();
    }

    private static void printSummary(TrackEnergyAnalyzer a) {
        System.out.println("---SYSTEM ENERGY SUMMARY---");
        System.out.printf("Mass (m)                  : %.3f kg%n", a.getMass());
        System.out.printf("Gravity (g)               : %.3f m/s^2%n", a.getGravity());
        System.out.printf("Initial Height (h0)       : %.3f m%n", a.getInitialHeight());
        System.out.printf("Initial Speed (v0)        : %.3f m/s%n", a.getInitialSpeed());
        System.out.printf("Initial PE (m*g*h0)       : %.2f J%n", a.getPotentialEnergy(a.getInitialHeight()));
        System.out.printf("Initial KE (0.5*m*v0^2)   : %.2f J%n", a.getKineticEnergy(a.getInitialSpeed()));
        System.out.printf("Total Mechanical Energy   : %.2f J%n", a.getTotalMechanicalEnergy());
        System.out.printf("Max Reachable Height      : %.3f m%n", a.getMaxHeight());
        System.out.printf("Max Speed (at h = 0 m)    : %.3f m/s%n", a.getMaxSpeed());
        System.out.println("-------------------------------------------------");
    }

    private static void evaluateSingleHeight(TrackEnergyAnalyzer a, double h) {
        System.out.println("--- point evaluation ---");
        System.out.printf("at height h = %.2f m:%n", h);
        if (h < 0) {
            System.out.println("Error: Elevation cannot be below the reference level (0 m).");
            return;
        }
        if (!a.isHeightReachable(h)) {
            System.out.printf("  Potential Energy PE(h)  = %.2f J%n", a.getPotentialEnergy(h));
            System.out.printf("  Total Energy Available  = %.2f J%n", a.getTotalMechanicalEnergy());
            System.out.println("  Status                  = UNREACHABLE (exceeds h_max)");
            return;
        }
        System.out.printf("  Potential Energy PE(h)  = %.2f J%n", a.getPotentialEnergy(h));
        System.out.printf("  Kinetic Energy   KE(h)  = %.2f J%n", a.getKineticEnergyAtHeight(h));
        System.out.printf("  Speed            v(h)   = %.3f m/s%n", a.getSpeedAtHeight(h));
        System.out.printf("  Total Energy     E_tot  = %.2f J%n", a.getTotalMechanicalEnergy());
    }

    private static void runSweepMenu(Scanner scanner, TrackEnergyAnalyzer a) {
        System.out.println("Choose Elevation Profile:");
        System.out.println("1. Preset Roller-Coaster Track Profile");
        System.out.println("2. Custom Elevation Array");
        System.out.print("Select profile (1-2): ");
        int option = readInt(scanner);

        double[] heights;
        if (option == 2) {
            int count = readInt(scanner, "How many elevation points? (2-20): ");
            if (count < 2) {
                count = 2;
            }
            if (count > 20) {
                count = 20;
            }
            heights = new double[count];
            for (int i = 0; i < count; i++) {
                heights[i] = readDouble(scanner, String.format("  Height h[%d] (m): ", i + 1));
                if (heights[i] < 0) {
                    System.out.println("  Notice: Negative height set to 0.0 m.");
                    heights[i] = 0.0;
                }
            }
        } else {
            double h0 = a.getInitialHeight();
            double hMax = a.getMaxHeight();
            heights = new double[]{h0, h0 * 0.75, h0 * 0.50, 0.0, h0 * 0.60, h0 * 0.25, hMax, hMax + 2.0};
        }

        double[][] rows = a.generateElevationSweep(heights);

        System.out.println("---------------------------------------------------------------------------------------");
        System.out.printf("%-6s | %-10s | %-13s | %-13s | %-13s | %-13s | %-10s%n",
                "Point", "h (m)", "PE (J)", "KE (J)", "Speed (m/s)", "E_total (J)", "Status");
        System.out.println("---------------------------------------------------------------------------------------");

        for (int i = 0; i < rows.length; i++) {
            double[] r = rows[i];
            boolean ok = r[5] == 1.0;
            if (ok) {
                System.out.printf("%-6d | %-10.2f | %-13.2f | %-13.2f | %-13.3f | %-13.2f | %-10s%n",
                        i + 1, r[0], r[1], r[2], r[3], r[4], "OK");
            } else {
                System.out.printf("%-6d | %-10.2f | %-13.2f | %-13s | %-13s | %-13.2f | %-10s%n",
                        i + 1, r[0], r[1], "---", "---", r[4], "UNREACH.");
            }
        }
        System.out.println("---------------------------------------------------------------------------------------");
    }

    /**
     * for crash out
     */
    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double val = scanner.nextDouble();
                scanner.nextLine();
                return val;
            } else {
                System.out.println("Invalid number. Please enter a numeric value.");
                scanner.nextLine();
            }
        }
    }

    /**
     * safely read integers
     */
    private static int readInt(Scanner scanner) {
        return readInt(scanner, "");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            if (!prompt.isEmpty()) {
                System.out.print(prompt);
            }
            if (scanner.hasNextInt()) {
                int val = scanner.nextInt();
                scanner.nextLine();
                return val;
            } else {
                System.out.print("Invalid input. Enter a whole number: ");
                scanner.nextLine();
            }
        }
    }
}
