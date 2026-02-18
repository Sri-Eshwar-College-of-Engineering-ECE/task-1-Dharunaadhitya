package repository;

import model.Patient;
import java.util.ArrayList;

public class PatientRepository {

    ArrayList<Patient> list = new ArrayList<>();

    public void add(Patient p) {

        list.add(p);
    }

    public Patient find(int id) {

        for (Patient p : list) {

            if (p.id == id)
                return p;
        }

        return null;
    }
}
