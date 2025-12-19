package h1;

import java.util.ArrayList;

public class PrioListe {
    public ArrayList<Patient> myList;

    public PrioListe() {
        myList = new ArrayList<>();
    }

    public void addPatient(Patient p) {
        int i = 0;

        while (true) {
        	
            if (i >= myList.toArray().length) {
                myList.add(p);
                return;
            }
            
            
            if (p.prio < myList.get(i).prio) {
                myList.add(i, p);
                return;
            }

            i++;
        }
    }

    public Patient getNextPatient() {
        if (myList.toArray().length == 0) {
            return null;
        }
        return myList.remove(0);
    }

    public int getPosition(Patient p) {
        int i = 0;

        while (i < myList.toArray().length) {
            if (myList.get(i) == p) {
                return i;
            }
            i++;
        }

        return -1;
    }
}
