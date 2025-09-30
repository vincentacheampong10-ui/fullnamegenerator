package com.pluralsight;

import java.util.Scanner;

public class FullNameGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your first name:");
        String firstName= scanner.nextLine();

        System.out.print("Enter your middle name (PRESS ENTER TO SKIP): ");
        String middleName= scanner.nextLine();

        System.out.print("Enter your last name:");
        String lastName= scanner.nextLine();

        System.out.print("Enter your suffix (PRESS ENTER TO SKIP):");
        String suffix= scanner.nextLine();

        stringfullname(middleName, suffix, firstName, lastName);
    }



    private static void stringfullname(String middleName, String suffix, String firstName, String lastName) {
        String fullName;
        if (middleName.isEmpty() && suffix.isEmpty()) {
            fullName= firstName + " " + middleName +" "+ lastName + " ,"+ suffix;
        } else if (middleName.isEmpty()){
           fullName= firstName + " " +" "+ lastName;
        } else if (suffix.isEmpty()) {
            fullName= firstName +" "+ middleName+" "+lastName;
        } else {
            fullName= firstName +" " +middleName+" "+ lastName+" "+ suffix;
        }
        System.out.println(" Your full name is:"+ fullName);
    }


}
