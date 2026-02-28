/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;
import java.util.Scanner;

class BankAccount {

    private String accountname;
    private double balance;

    public BankAccount(String accountname, double balance) {
        this.accountname = accountname;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful");
            System.out.println("Current balance:"+balance);
        }
        else {
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
            System.out.println("Current balance:"+balance);
        }
        else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public String getAccountname() {
        return accountname;
    }
}

public class Mavenproject1{
    public static void main(String[] args) {

        Scanner user = new Scanner(System.in);

        System.out.print("Enter account holder name: ");
        String name =user.nextLine();

        System.out.print("Enter initial balance: ");
        double initial = user.nextDouble();

        BankAccount account = new BankAccount(name, initial);

        int choice;

        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            choice = user.nextInt();

            switch (choice) {
            case 1:
                System.out.print("Enter amount to deposit: ");
                double depositAmount = user.nextDouble();
                account.deposit(depositAmount);
                break;

            case 2:
                System.out.print("Enter amount to withdraw: ");
                double withdrawAmount = user.nextDouble();
                account.withdraw(withdrawAmount);
                break;

            case 3:
                account.checkBalance();
                break;

            case 4:
                System.out.println("Thank you for using the bank system");
                break;

            default:
                System.out.println("Invalid choice");
            }

        } while (choice != 4);

        user.close();
    }
}
