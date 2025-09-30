package com.pluralsight;

import java.util.Scanner;

public class FullNameParser {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        namePaser(scanner);
    }

    public static void namePaser (Scanner scanner) {
        System.out.print("Enter your full name:");
        String fullName= scanner.nextLine();
        fullName=fullName.trim();


    }



}
