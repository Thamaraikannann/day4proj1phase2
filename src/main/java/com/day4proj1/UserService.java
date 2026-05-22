package com.day4proj1;

public class UserService {

    public void registerUser(User user) throws InvalidAgeException {

        if (user.getAge() < 18) {

            throw new InvalidAgeException(
                    "Age must be 18 or above for user: "
                            + user.getUsername());
        }

        System.out.println("User registered successfully!");
        System.out.println("Username : " + user.getUsername());
        System.out.println("Age      : " + user.getAge());
    }
}