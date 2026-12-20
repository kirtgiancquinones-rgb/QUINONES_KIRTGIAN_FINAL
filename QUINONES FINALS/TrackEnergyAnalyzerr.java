/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quinones.java;

/**
 *
 * @author Admin
 */
public class TrackEnergyAnalyzer {
    // private parts

    private double mass;          // m (kg)
    private double initialHeight; // h0 (m)
    private double initialSpeed;  // v0 (m/s)
    private double gravity;       // g (m/s^2)

    // default constructor
    public TrackEnergyAnalyzer() {
        this(10.0, 20.0, 0.0, 9.81); // Default: 10 kg object released from rest at 20 m
    }

    // parameterized constructor routing inputs through validated setters
    public TrackEnergyAnalyzer(double mass, double initialHeight, double initialSpeed, double gravity) {
        setMass(mass);
        setInitialHeight(initialHeight);
        setInitialSpeed(initialSpeed);
        setGravity(gravity);
    }

    //  validated Mutators (Setters)
    public void setMass(double mass) {
        if (mass <= 0) {
            System.out.println("Error: Mass (m) must be positive. Defaulting to 1.0 kg.");
            this.mass = 1.0;
        } else {
            this.mass = mass;
        }
    }

    public void setInitialHeight(double initialHeight) {
        if (initialHeight < 0) {
            System.out.println("Error: Initial height (h0) cannot be negative. Defaulting to 0.0 m.");
            this.initialHeight = 0.0;
        } else {
            this.initialHeight = initialHeight;
        }
    }

    public void setInitialSpeed(double initialSpeed) {
        if (initialSpeed < 0) {
            System.out.println("Error: Initial speed (v0) cannot be negative. Defaulting to 0.0 m/s.");
            this.initialSpeed = 0.0;
        } else {
            this.initialSpeed = initialSpeed;
        }
    }

    public void setGravity(double gravity) {
        if (gravity <= 0) {
            System.out.println("Error: Gravity (g) must be positive. Defaulting to 9.81 m/s^2.");
            this.gravity = 9.81;
        } else {
            this.gravity = gravity;
        }
    }

    // accessors (Getters)
    public double getMass() {
        return mass;
    }

    public double getInitialHeight() {
        return initialHeight;
    }

    public double getInitialSpeed() {
        return initialSpeed;
    }

    public double getGravity() {
        return gravity;
    }

    //  behavioral & Computational Methods (Modular Engineering Formulas)
    /**
     * potential Energy: PE = m * g * h (Joules)
     */
    public double getPotentialEnergy(double height) {
        return mass * gravity * height;
    }

    /**
     * kinetic Energy from speed: KE = 0.5 * m * v^2 (Joules)
     */
    public double getKineticEnergy(double speed) {
        return 0.5 * mass * speed * speed;
    }

    /**
     * total conserved mechanical energy: E_total = PE0 + KE0 (Joules)
     */
    public double getTotalMechanicalEnergy() {
        return getPotentialEnergy(initialHeight) + getKineticEnergy(initialSpeed);
    }

    /**
     * checks whether the object has enough energy to reach a given height
     */
    public boolean isHeightReachable(double height) {
        return height >= 0 && getPotentialEnergy(height) <= getTotalMechanicalEnergy() + 1e-9;
    }

    /**
     * kinetic energy at a given elevation: KE = E_total - PE(h) (Joules)
     */
    public double getKineticEnergyAtHeight(double height) {
        double ke = getTotalMechanicalEnergy() - getPotentialEnergy(height);
        return Math.max(0.0, ke);
    }

    /**
     * speed at a given elevation: v = sqrt(2 * KE / m) (m/s)
     */
    public double getSpeedAtHeight(double height) {
        if (!isHeightReachable(height)) {
            return Double.NaN; // unreachable elevation
        }
        return Math.sqrt((2.0 * getKineticEnergyAtHeight(height)) / mass);
    }

    /**
     * maximum theoretically reachable height (when v = 0): h_max = E_total / (m
     * * g)
     */
    public double getMaxHeight() {
        return getTotalMechanicalEnergy() / (mass * gravity);
    }

    /**
     * maximum speed along the track (at reference height h = 0): v_max = sqrt(2
     * * E_total / m)
     */
    public double getMaxSpeed() {
        return Math.sqrt((2.0 * getTotalMechanicalEnergy()) / mass);
    }

    /**
     * generates a parametric sweep across an array of track elevations. Each
     * row contains: { h, PE(h), KE(h), v(h), E_total, reachable (1.0 or 0.0) }
     */
    public double[][] generateElevationSweep(double[] heights) {
        double[][] table = new double[heights.length][6];
        double totalE = getTotalMechanicalEnergy();

        for (int i = 0; i < heights.length; i++) {
            double h = heights[i];
            boolean reachable = isHeightReachable(h);
            double pe = getPotentialEnergy(h);
            double ke = reachable ? getKineticEnergyAtHeight(h) : 0.0;
            double v = reachable ? getSpeedAtHeight(h) : Double.NaN;

            table[i][0] = h;
            table[i][1] = pe;
            table[i][2] = ke;
            table[i][3] = v;
            table[i][4] = totalE;
            table[i][5] = reachable ? 1.0 : 0.0;
        }
        return table;
    }
}
