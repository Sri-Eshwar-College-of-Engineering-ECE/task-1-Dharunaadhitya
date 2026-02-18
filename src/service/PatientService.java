package service;

import model.Patient;
import repository.PatientRepository;

public class PatientService {

    PatientRepository repo = new PatientRepository();

    public void register(int id, String name) {

        Patient p = new Patient(id, name);

        repo.add(p);

        System.out.println("Patient added");
    }

    public void view(int id) {

        Patient p = repo.find(id);

        if (p != null) {

            System.out.println("ID: " + p.id);
            System.out.println("Name: " + p.name);
        }
        else {

            System.out.println("Not found");
        }
    }
}
