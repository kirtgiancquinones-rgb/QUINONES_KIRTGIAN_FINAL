# Conservation of Mechanical Energy Track Analyzer

**Author:** Kirt Gian Quiñones  
**Course:** Programming Logic and Design (CpE)  
**Paradigm:** Object-Oriented Programming (Classes, Objects, Constructors, Encapsulation)

## Overview
A Java console engineering solver and simulator that models frictionless conservation of mechanical energy along an elevation profile:

$$E_{\text{total}} = PE + KE = mgh + \frac{1}{2}mv^2 = \text{constant}$$

It computes potential energy ($PE$), kinetic energy ($KE$), total conserved energy ($E_{\text{total}}$), instantaneous speed ($v$), maximum reachable height ($h_{\max}$), and maximum speed ($v_{\max}$), and displays an aligned parametric sweep table across preset or custom track elevations.

## Project Structure
- `TrackEnergyAnalyzer.java` — Domain/Solver model class (encapsulated `private` fields, validated setters, default and parameterized constructors, 9 modular computational methods, zero `Scanner` calls).
- `Main.java` — Driver class handling console menus, input validation, and `System.out.printf` table formatting.

## AI-Usage Disclosure
- **Tool used:** Gemini (Google)
- **How AI was used:** Assistance was used for debugging, verifying physics formulas, outlining the OOP class structure, and guiding the overall development process.
- **Verification:** All formulas and program outputs were reviewed and tested locally to confirm accuracy against hand-calculated test cases.
