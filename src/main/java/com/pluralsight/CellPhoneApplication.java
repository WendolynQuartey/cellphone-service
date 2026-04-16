package com.pluralsight;
import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        CellPhone phone1 = new CellPhone();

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


        System.out.println("This phone's serial number is " + phone1.getSerialNumber());
        System.out.println("This phone's model is " + phone1.getModel());
        System.out.println("This phone's carrier is " + phone1.getCarrier());
        System.out.println("This phone number is + " + phone1.getPhoneNumber());
        System.out.println("The owner of this phone is " + phone1.getOwner());
    }


}
