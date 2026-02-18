package main;

import java.util.Scanner;
import service.PatientService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PatientService service = new PatientService();

        System.out.println("Enter ID:");
        int id = sc.nextInt();

        System.out.println("Enter Name:");
        String name = sc.next();

        service.register(id, name);

        System.out.println("Enter ID to view:");
        int searchId = sc.nextInt();

        service.view(searchId);

        sc.close();
    }
}
