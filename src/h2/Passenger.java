package h2;

public class Passenger {

    String name;
    int planned, visited;
    boolean ticket;

    Passenger(String name, int planned, boolean ticket) {
        visited = 0;
        this.name = name;
        this.planned = planned;
        this.ticket  = ticket;
    }
}
