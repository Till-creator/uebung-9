package h2;

import java.util.Objects;

public class Passenger {
    private String name;
    private int planned;
    private int visited;
    private boolean ticket;

    public Passenger(String name, int planned, boolean ticket) {
        this.name = name;
        this.planned = planned;
        this.ticket = ticket;
        this.visited = 0;
    }

    public String getName() {
        return name;
    }

    public int getPlanned() {
        return planned;
    }

    public int getVisited() {
        return visited;
    }

    public boolean hasTicket() {
        return ticket;
    }

    public void visitNextStop() {
        visited++;
    }

    public boolean shouldExit() {
        return visited == planned;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Passenger)) return false;
        Passenger that = (Passenger) o;
        return planned == that.planned &&
                visited == that.visited &&
                ticket == that.ticket &&
                Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, planned, visited, ticket);
    }

    @Override
    public String toString() {
        return name + " (planned=" + planned + ", visited=" + visited + ", ticket=" + ticket + ")";
    }
}
