package h1;

import java.util.ArrayList;

public class PrioListe {

    ArrayList<Patient> myList = new ArrayList<>();

    public void addPatient(Patient p) {

        for (int i = 0; i < myList.toArray().length; i++) {
            if (myList.get(i).prio < p.prio) {
                myList.add(i, p);
                return;
            }
        }
        myList.add(p);
    }

    public Patient getNextPatient() {
        Patient temp = myList.getFirst();
        myList.removeFirst();
        return temp;
    }

    public int getPosition(Patient p) {
        return myList.indexOf(p);
    }

    //Debug Print Funktion
    public void print() {
        StringBuilder temp = new StringBuilder();
        for(int i = 0; i < myList.toArray().length; i++) {
            if(i != 0) { temp.append(", ");}
            temp.append("[").append(myList.get(i).name).append(" ").append(myList.get(i).prio).append("]");
        }

        System.out.println(temp);
    }

}
