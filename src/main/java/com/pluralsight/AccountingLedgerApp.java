package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class AccountingLedgerApp {
    //create scanner that can take user input
    public static Scanner scanner = new Scanner(System.in);

    //main class to run our app
    public static void main(String[] args) {

        //here we have a variable to check and see if our is running
        boolean working = true;
        while (working) {


            String option = homeScreen();
            //below is a switch case for our screen/menu options
            //each option will take the user to a different screen in our app
            switch (option.toUpperCase()) {
                case "A":
                    depositScreen();

                    break;

                case "P":
                    paymentScreen();
                    break;

                case "V":
                    System.out.println("In case V");
                    break;
                case "E":
                    System.out.println("In case E");
                    working = false;
                    break;

                default:
                    System.out.println("invalid selection");

            }
        }


    }
    public static String homeScreen(){
        //intro to user menu
        //What would you like to do
        //list options
        //
        System.out.println("Welcome to the Mark Gym Acounting Ledger ");
        System.out.println("What would you like to do? ");
        System.out.println("""
               \tAdd Deposit(A)
               \tAdd Payment(P)
               \tView Receipts(V)
               \tExit menu(E)
                """);;
        // user makes selection
        return scanner.nextLine();

    }
    //this will make a method for the deposit screen
    public static void depositScreen(){
        System.out.println("You are making a deposit");
        System.out.println("What is the vendor?");
        String vendor = scanner.nextLine();
        System.out.println("What is the item description?");
        String description = scanner.nextLine();
        System.out.println("How much are you depositing?");
        double amount = scanner.nextDouble();

        //this will eat the next like to avoid problems
        scanner.nextLine();

        // creating a new receipt from user input
        Receipts newDeposit = new Receipts(LocalDate.now(),LocalTime.now(),description,vendor,amount);

        //this will write to our csv file and allow us to update it
        try{
            BufferedWriter receiptsCsv = new BufferedWriter(new FileWriter("src/main/resources/receipts.csv",true));
            //add new line to csv file
            receiptsCsv.newLine();
            receiptsCsv.write(newDeposit.getDate()+"|"+newDeposit.getTime()+"|"+newDeposit.getDescription()+"|"+newDeposit.getVendor()+"|"+newDeposit.getAmount());
            System.out.println("Thank you for making a deposit!");
            receiptsCsv.close();
        //this will attempt to notify us in the case of an error when trying to locate the csv file
        }catch (IOException e){
            System.out.println("could not complete action"+e);
        }
    }
    public static void paymentScreen() {
        System.out.println("You are making a payment");
        System.out.println("What is the vendor?");
        String vendor = scanner.nextLine();
        System.out.println("What is the item description?");
        String description = scanner.nextLine();
        System.out.println("How much are you paying?");
        double amount = scanner.nextDouble();

        //this will eat the next like to avoid problems
        scanner.nextLine();

        // creating a new receipt from user input
        Receipts newPayment = new Receipts(LocalDate.now(),LocalTime.now(),description,vendor,-amount);

        try{
            BufferedWriter receiptsCsv = new BufferedWriter(new FileWriter("src/main/resources/receipts.csv",true));
            //add new line to csv file
            receiptsCsv.newLine();
            receiptsCsv.write(newPayment.getDate()+"|"+newPayment.getTime()+"|"+newPayment.getDescription()+"|"+newPayment.getVendor()+"|"+newPayment.getAmount());
            System.out.println("Thank you for making a payment!");
            receiptsCsv.close();
        //this will attempt to notify us in the case of an error when trying to locate the csv file
        }catch (IOException e){
            System.out.println("could not complete action"+e);
        }

    }


}
