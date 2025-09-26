package com.pluralsight;

import java.util.Scanner;

public class MortagageCalculator {
    public static void main(String[] args) {
        Scanner math = new Scanner(System.in);

        System.out.print("Enter Loan Amount: ");
        double loanAmount = math.nextDouble();

        System.out.print("Enter Interest Rate: ");
        double interestRate = math.nextDouble();

        System.out.print("Enter Loan Length (In Years): ");
        int loanInYears = math.nextInt();

        // calculation
        double r = interestRate / 12;
        int n = loanInYears * 12;
        double i = r / 12;

        // monthly
       double monthlyPayment =loanAmount * i * Math.pow(1+i,n) / Math.pow(1+i,n) - 1;

       //total
        double totalInterest = (monthlyPayment * n) - loanAmount;

        System.out.printf("Total Monthly Payment: %.2f \n", monthlyPayment);
        System.out.printf("Total Interest: %.2f", totalInterest);



    }



}
