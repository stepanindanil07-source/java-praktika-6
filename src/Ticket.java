public class Ticket implements Comparable<Ticket> {

    private int id;
    private int priority;

    public Ticket(int id, int priority) {
        this.id = id;
        this.priority = priority;
    }

    @Override
    public int compareTo(Ticket other) {
        int result = Integer.compare(this.priority, other.priority);

        if (result == 0) {
            return Integer.compare(this.id, other.id);
        }

        return result;
    }

    @Override
    public String toString() {
        return "Ticket{id=" + id +
                ", priority=" + priority + '}';
    }
}