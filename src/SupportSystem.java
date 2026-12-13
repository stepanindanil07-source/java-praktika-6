import java.util.*;

public class SupportSystem {

    private Queue<String> requests = new ArrayDeque<>();

    private PriorityQueue<Ticket> tickets = new PriorityQueue<>();


    public void addRequest(String request) {
        requests.offer(request);
    }

    public void showNextRequest() {
        System.out.println("Следующая заявка: " + requests.peek());
    }

    public void processTwoRequests() {

        for (int i = 0; i < 2; i++) {
            System.out.println("Обработана: " + requests.poll());
        }
    }

    public void printRequests() {

        System.out.println("\nОставшиеся заявки:");

        for (String request : requests) {
            System.out.println(request);
        }
    }

    public void addTicket(Ticket ticket) {
        tickets.offer(ticket);
    }

    public void printTickets() {

        System.out.println("\nОчередь через for-each:");

        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }
    }

    public void processTickets() {

        System.out.println("\nПорядок обработки заявок:");

        while (!tickets.isEmpty()) {
            System.out.println(tickets.poll());
        }
    }

    public void demonstrateEmptyQueue() {

        Queue<String> emptyQueue = new ArrayDeque<>();

        System.out.println("\npoll(): " + emptyQueue.poll());

        try {
            emptyQueue.remove();
        } catch (NoSuchElementException e) {
            System.out.println("remove(): очередь пуста!");
        }
    }
}