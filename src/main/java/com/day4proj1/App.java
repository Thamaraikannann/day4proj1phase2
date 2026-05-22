package com.day4proj1;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserService();

        while (true) {

            System.out.print("Enter username or type exit to stop: ");
            String username = scanner.nextLine();

            if (username.equalsIgnoreCase("exit")) {
                System.out.println("Application stopped.");
                break;
            }

            System.out.print("Enter age: ");
            int age = scanner.nextInt();
            scanner.nextLine();

            User user = new User(username, age);

            try {

                userService.registerUser(user);

            } catch (InvalidAgeException e) {

                System.out.println("Exception: " + e.getMessage());

                ErrorLogger.logError(e.getMessage());
            }

            System.out.println("-------------------------");
        }

        scanner.close();
    }
}