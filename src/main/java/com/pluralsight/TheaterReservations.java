package com.pluralsight;

import java.util.Scanner;

public class TheaterReservations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Enter your name:");
        String name = scanner.nextLine();
        System.out.println("What date will you be coming (MM/dd/yyyy):");
        String date = scanner.nextLine();
        System.out.println("Hom many tickets would you like?");
        int numberOfTickets = scanner.nextInt();

//        System.out.printf("""
//                Name: %s
//                Date: %S
//                Number of tickets: %d
//                """,name, date, ticketAmount);

        System.out.printf("%d ticket reserved for %s under %s", numberOfTickets, name, date);


    }
}
