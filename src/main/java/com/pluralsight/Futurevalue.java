package com.pluralsight;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Futurevalue {
    public static void main(String[] args) {
        Scanner value = new Scanner(System.in);

        System.out.print("Enter your deposit: ");
        double deposit = value.nextDouble();

        System.out.print("Interest rate: ");
        double rate = value.nextDouble();

        System.out.print("Year user: ");
        int year = value.nextInt();

        //now math things
        double r = rate / 100;
        int daysInYear = 365;
        double numberOfDay = daysInYear * year;

        double fV = deposit * Math.pow(1 + (r / daysInYear ), numberOfDay );

        // total
        double totalInterestEarned = fV - deposit;

        System.out.printf("Future Value: %.2f \n", fV);
        System.out.printf("Interest rate: %.2f \n", totalInterestEarned);


    }
}
