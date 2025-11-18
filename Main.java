package com.password;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PasswordAnalyzer analyzer = new PasswordAnalyzer();

        System.out.print("Enter password to analyze: ");
        String pwd = sc.nextLine();

        int score = analyzer.analyze(pwd);
        String rating = analyzer.getRating(score);

        System.out.println("\nPassword Score: " + score + "/100");
        System.out.println("Strength: " + rating);
    }
}
