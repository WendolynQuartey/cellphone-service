package com.pluralsight;
import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        CellPhone phone1 = new CellPhone();
        CellPhone phone2 = new CellPhone();
        Scanner scanner = new Scanner(System.in);

        System.out.print("What is the serial number? ");
        phone1.setSerialNumber(scanner.nextInt());

        scanner.nextLine();


        System.out.print("\nWhat model is the phone? ");
        phone1.setModel(scanner.nextLine());

        System.out.print("\nWho is the carrier? ");
        phone1.setCarrier(scanner.nextLine());

        System.out.print("\nWhat is the phone number? ");
        phone1.setPhoneNumber(scanner.nextLine());

        System.out.print("\nWho is the owner of the phone? ");
        phone1.setOwner(scanner.nextLine());


        phone2.setSerialNumber(740392185);
        phone2.setModel("Samsung Galaxy S24");
        phone2.setCarrier("T-Mobile");
        phone2.setPhoneNumber("555-736-8249");
        phone2.setOwner("Alex Morgan");

        display(phone1);
        display(phone2);

        System.out.println(phone1.dail(phone2.getPhoneNumber()));
        System.out.println(phone2.dail(phone1.getPhoneNumber()));

    }

    public static void display(CellPhone phone) {
        System.out.println("=== Cell Phone Details ===");
        System.out.println("Serial Number: " + phone.getSerialNumber());
        System.out.println("Model: " + phone.getModel());
        System.out.println("Carrier: " + phone.getCarrier());
        System.out.println("Phone Number: " + phone.getPhoneNumber());
        System.out.println("Owner: " + phone.getOwner());
        System.out.println("=========================");
    }



}
