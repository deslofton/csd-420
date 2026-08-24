/*
 * Name: Desarai Lofton
 * Course: CSD 420-306
 * Assignment: Module 2
 * Date: August 23, 2026
 *
 * Purpose:
 * This program reads the contents of desarai_datafile.dat
 * and displays the stored data to the user.
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LoftonReadData {

    public static void main(String[] args) {

        // Create a File object for the data file.
        File dataFile = new File("desarai_datafile.dat");

        /*
         * Check that the file exists before attempting
         * to read its contents.
         */
        if (!dataFile.exists()) {
            System.out.println("The data file does not exist.");
            return;
        }

        /*
         * Scanner reads the file one line at a time.
         * Each line is displayed in the Terminal.
         */
        try (Scanner input = new Scanner(dataFile)) {

            System.out.println("Data stored in desarai_datafile.dat:");
            System.out.println("-----------------------------------");

            while (input.hasNextLine()) {
                System.out.println(input.nextLine());
            }

        } catch (FileNotFoundException e) {

            System.out.println(
                    "An error occurred while reading the file.");

            e.printStackTrace();
        }
    }
}
