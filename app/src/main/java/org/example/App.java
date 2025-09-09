package org.example;

import java.util.Scanner;

public class App {
  public int getInput() {
    Scanner input = new Scanner(System.in);
    int min = 1;
    int max = 500;
    System.out.println("Please enter a value from 1 to 500: ");
    int value = input.nextInt();

    while (value < min || value > max) {
      System.out.println("Your value is invalid");
      System.out.println("Please enter a value: ");
      value = input.nextInt();
    }
    // Implement your function here
      return value;
  }

  public static void main(String[] args) {
    // Test your function here in a driver program
    App app = new App();
    int newValue = app.getInput();
    System.out.println("The value chosen by the user is: " + newValue);
  }
}