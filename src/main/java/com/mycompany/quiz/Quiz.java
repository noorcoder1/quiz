
package com.mycompany.quiz;

import java.io.*;

public class Quiz {

    public static void main(String[] args) throws IOException {

        // Writing to a file
        FileWriter writer = new FileWriter("quiz.txt");

        writer.write("Hello, welcome to Java!\n");
        writer.write("This is our quiz.");

        writer.close();

        System.out.println("Text written successfully.");

        // Reading from the same file
        FileReader reader = new FileReader("quiz.txt");

        int character;

        System.out.println("\nReading from the file:");

        while ((character = reader.read()) != -1) {
            System.out.print((char) character);
        }

        reader.close();
    }
}
   
