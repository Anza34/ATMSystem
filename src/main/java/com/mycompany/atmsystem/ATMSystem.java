/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atmsystem;

/**
 *
 * @author Student
 */
import java.util.Scanner;

public class ATMSystem{
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = input.nextLine();

        System.out.println("Enter Account Balance: ");
        double balance = input.nextDouble();

        System.out.println("Enter amount to withdraw:");
        double withdrawalAmount = input.nextDouble();

        if( withdrawalAmount > balance){
            System.out.println("Insufficient");
        } else if (withdrawalAmount <= 0){
            System.out.println("Invalid withdrawal amount");
        } else if (withdrawalAmount %10!=0){
            System.out.println("withdrawal amount must be in multiples of 10");
        } else {
            System.out.println("Withdrawal successful");

            balance -= withdrawalAmount;
            System.out.println("Balance remaining" + balance );

        }








    }
}
