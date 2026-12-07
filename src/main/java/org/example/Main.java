package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
   public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       double balance = 2500.75;
       int x;

       final int CORRECT_PIN = 1234;
       final int MAX_ATTEMPTS = 3;
       int attempts = 0;
       boolean valid = false;


       while (attempts < MAX_ATTEMPTS && !valid) {
           System.out.print("Enter a 4-digit PIN: ");
           int enteredPin = input.nextInt();
           attempts++;

           if (enteredPin == CORRECT_PIN) {
               valid = true;
           } else if (attempts < MAX_ATTEMPTS) {
               System.out.println("Incorrect PIN. Attempts remaining: " + (MAX_ATTEMPTS - attempts));
           }
       }

       if (!valid) {
           System.out.println("Your account has been locked.");
           input.close();
           return;
       }

            System.out.println("initial balance " + balance);




       System.out.println("choose an option:");

        do{

            System.out.println("======ATM======");
            System.out.println("1.check balance");
            System.out.println("2.deposite");
            System.out.println("3.withdraw");
            System.out.println("4.show account status");
            System.out.println("5.exit");
            System.out.println("===============");
            x= input.nextInt();


         switch (x) {
            case 1:
                System.out.println("curent balance " + balance);
                break;
            case 2:
                double deposite;
                System.out.println("enter a deposite amount :");
                deposite = input.nextDouble();
                if (deposite < 0) {
                    System.out.println("Invalid amount");

                }
                balance -= deposite;
                break;

            case 3:
                double amount;
                System.out.println("enter an amount :");
                amount = input.nextDouble();
                if (amount < 0 || amount > balance) {
                    System.out.println("insufficient balance");

                } else
                    balance -= amount;
                break;
            case 4:
                if (balance >= 5000) {
                    System.out.println(" VIP customer");
                } else if (balance < 5000 && balance >= 1000) {
                    System.out.println("regular customer");

                } else
                    System.out.println("low balance");
                break;
            case 5:
                System.out.println("Thank you for using our atm");
                break;
            default:
                System.out.println("invalid option");
                break;
         }


        }while (x!=0);

    }
}
