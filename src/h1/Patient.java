package h1;

import java.util.Objects;

public class Patient {
    private String name;
    private int prio;

    public Patient(String name, int prio) {
        this.name = name;
        this.prio = prio;
    }

    public String getName() {
        return name;
    }

    public int getPrio() {
        return prio;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Patient)) return false;
        Patient patient = (Patient) o;
        return prio == patient.prio && Objects.equals(name, patient.name);
    }

    public int hashCode() {
        return Objects.hash(name, prio);
    }

    public String toString() {
        return name + " (prio=" + prio + ")";
    }
}
