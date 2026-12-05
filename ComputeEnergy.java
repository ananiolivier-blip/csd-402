/*
 * Name: Amaizo
 * Date: December 4, 2026
 * Assignment: Module 1 - Water Heating Energy
 * Course: CSD402
 * Description: Calculates the energy (Joules) needed to heat water
 *              from an initial to a final temperature.
 */
import java.util.Scanner;

public class ComputeEnergy {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user for the amount of water
        System.out.print("Enter the amount of water in kilograms: ");
        double waterMass = input.nextDouble();

        // Prompt the user for the temperatures
        System.out.print("Enter the initial temperature (Celsius): ");
        double initialTemperature = input.nextDouble();

        System.out.print("Enter the final temperature (Celsius): ");
        double finalTemperature = input.nextDouble();

        // Calculate the energy in Joules
        double q = waterMass * (finalTemperature - initialTemperature) * 4184;

        // Display the result
        System.out.println("The energy needed is " + q + " Joules");

        input.close();
    }
}
