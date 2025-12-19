package h1;

public class H1_main {
    public static void main(String[] args) {
        PrioListe liste = new PrioListe();

        Patient A = new Patient("A", 1);
        Patient B = new Patient("B", 10);
        Patient C = new Patient("C", 5);
        Patient D = new Patient("D", 7);

        liste.addPatient(A);
        liste.addPatient(B);
        liste.addPatient(C);
        liste.addPatient(D);

        for (Patient p : liste.myList) {
            System.out.println(p.name + " " + p.prio);
        }

        System.out.println("Next: " + liste.getNextPatient().name);
        System.out.println("Position D: " + liste.getPosition(D));
    }
}
