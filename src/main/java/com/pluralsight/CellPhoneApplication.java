package com.pluralsight;
import java.util.Scanner;

public class CellPhoneApplication {

    public static void main(String[] args) {
        CellPhone cellPhone1 = new CellPhone();
        CellPhone cellPhone2 = new CellPhone();

        Scanner input = new Scanner(System.in);

        System.out.print("What is the serial number? ");
        cellPhone1.setSerialNumber(input.nextInt());
        input.nextLine();

        System.out.print("What model is the phone? ");
        cellPhone1.setModel(input.nextLine());

        System.out.print("Who is the carrier? ");
        cellPhone1.setCarrier(input.nextLine());

        System.out.print("What is the phone number? ");
        cellPhone1.setPhoneNumber(input.nextLine());

        System.out.print("Who is the owner of the phone? ");
        cellPhone1.setOwner(input.nextLine());

        System.out.println(cellPhone1.getSerialNumber());
        System.out.println(cellPhone1.getModel());
        System.out.println(cellPhone1.getCarrier());
        System.out.println(cellPhone1.getPhoneNumber());
        System.out.println(cellPhone1.getOwner());


        cellPhone1.dial(cellPhone2.getPhoneNumber());
        cellPhone2.dial(cellPhone1.getPhoneNumber());
    }

    public static void display(CellPhone cellPhone2) {
        display(cellPhone2);
        display(new CellPhone());
    }

}







