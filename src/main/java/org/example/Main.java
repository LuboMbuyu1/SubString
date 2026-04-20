package org.example;
import java.util.Scanner;
import java.util.Random;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
    Scanner sc = new Scanner(System.in);
    Random r = new Random();
        // Prompt the user for their name
        System.out.println("Enter your name: ");
        String name = sc.nextLine();

        // Check if the name is long enough to extract 4 characters
        if (name.length() <= 4) {
            System.out.println("Name must be at least 4 characters long.");
        } else {
            // Generate a random index to extract 4 characters from the name
            int maxStartIndex = name.length() - 4;
            int startIndex = r.nextInt(maxStartIndex);

            // Extract 4 characters from the name starting from the random index
            String nickname = name.substring(startIndex, startIndex + 4);

            // Display the original name and the generated nickname
            System.out.println("\nOriginal name: " + name);
            System.out.println("Nickname: " + nickname);
        }
    }
}
