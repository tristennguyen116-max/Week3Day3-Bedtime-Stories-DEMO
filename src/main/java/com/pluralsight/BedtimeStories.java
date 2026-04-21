package com.pluralsight;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class BedtimeStories {
     public static void main(String[] args) {

         // Create keyboard input reader
         // BufferedReader → makes reading text easier (readLine())
        try (BufferedReader console =
                     new BufferedReader(new InputStreamReader(System.in))) {

            // System.in → keyboard input (what you type)
            // Ask user for file name
            System.out.print("Enter the name of a story file txt: ");
            String fileName = console.readLine();

            // InputStreamReader → converts bytes → atext
            // Load file from resources
            InputStream inputStream =
                    BedtimeStories.class.getClassLoader()
                            .getResourceAsStream(fileName);

            // Check if file exists
            if (inputStream == null) {
                System.out.println("File not found in resources: " + fileName);
                return;
            }
            // Start try block
            // Wrap file reading tools
            try (InputStream is = inputStream;
                 BufferedReader fileReader =
                         new BufferedReader(new InputStreamReader(is))) {

                String line;
                int lineNumber = 1;

                // Loop through file
                while ((line = fileReader.readLine()) != null) {
                    // Print each line
                    System.out.println(lineNumber + ". " + line);
                    lineNumber++;
                }
            }
            // Error handling
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}





