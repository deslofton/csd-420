/*
 * Name: Desarai Lofton
 * Course: CSD 420-306
 * Assignment: Module 2
 * Date: August 23, 2026
 *
 * Purpose:
 * This program creates an array of five random integers
 * and an array of five random double values. The values
 * are written to desarai_datafile.dat. If the file already
 * exists, the new data is appended instead of replacing
 * the existing data.
 */

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class LoftonWriteData {

    public static void main(String[] args) {

        // Arrays that will store the random values.
        int[] integers = new int[5];
        double[] doubles = new double[5];

        Random random = new Random();

        // Generate five random integers from 1 through 100.
        for (int i = 0; i < integers.length; i++) {
            integers[i] = random.nextInt(100) + 1;
        }

        // Generate five random double values from 0 through 100.
        for (int i = 0; i < doubles.length; i++) {
            doubles[i] = random.nextDouble() * 100;
        }

        /*
         * The true parameter tells FileWriter to use append mode.
         * If the file does not exist, Java creates it.
         * If it already exists, the new values are added to it.
         */
        try (FileWriter fileWriter =
                     new FileWriter("desarai_datafile.dat", true);

             PrintWriter output =
                     new PrintWriter(fileWriter)) {

            output.println("Random Integers:");

            for (int number : integers) {
                output.print(number + " ");
            }

            output.println();
            output.println("Random Doubles:");

            for (double number : doubles) {
                output.printf("%.2f ", number);
            }

            output.println();
            output.println("--------------------");

            System.out.println(
                    "Data successfully added to desarai_datafile.dat");

        } catch (IOException e) {

            System.out.println(
                    "An error occurred while writing the file.");

            e.printStackTrace();
        }
    }
}
