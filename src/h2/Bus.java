package h2;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Bus {

    ArrayList<Passenger> passengers;

    Bus() {
         passengers = new ArrayList<>();
    }

    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    public void exitBus(Passenger p) {
        if(p.visited == p.planned) {
            passengers.remove(p);
        }
    }

    public void nextStop(Passenger[] boarding) {
        for (int i = 0; i < passengers.toArray().length; i++) {
            passengers.get(i).visited++;
            exitBus(passengers.get(i));
        }
        for (int i = 0; i < boarding.length; i++) {
            passengers.add(boarding[i]);
        }
    }

    public void nextStop() {
        for (int i = 0; i < passengers.toArray().length; i++) {
            passengers.get(i).visited++;
        }
    }

    public ArrayList<Passenger> findPassengerWithoutTickets() {
        ArrayList<Passenger> temp = new ArrayList<>();

        for(int i = 0; i < passengers.toArray().length; i++) {
            if(!passengers.get(i).ticket) {
                temp.add(passengers.get(i));
                passengers.remove(i);
            }
        }
        return temp;
    }

    public void transferPassengers(Bus otherBus, String[] passengerNames) {

        for(int i = 0; i < passengerNames.length; i++) {

            if(i > passengers.toArray().length - 1) {break;}

            if(passengerNames[i].equals(passengers.get(i).name)) {
                otherBus.enterBus(passengers.get(i));
                passengers.remove(passengers.get(i));
            }
        }

    }

    //Debug print method
    public void print() {
        StringBuilder temp = new StringBuilder();

        for(int i = 0; i < passengers.toArray().length; i++) {
            if(i != 0) {temp.append(", ");}
            temp.append("[").append(passengers.get(i).name).append(", ").append("Stops: ").append(passengers.get(i).planned).append(", Ticket: ").append(passengers.get(i).ticket).append("]");
        }
        System.out.println(temp);
    }
}
