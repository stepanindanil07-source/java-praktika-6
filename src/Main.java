public class Main {

    public static void main(String[] args) {

        SupportSystem support = new SupportSystem();

        support.addRequest("Заявка №1");
        support.addRequest("Заявка №2");
        support.addRequest("Заявка №3");
        support.addRequest("Заявка №4");
        support.addRequest("Заявка №5");


        support.showNextRequest();
        support.processTwoRequests();
        support.printRequests();


        System.out.println("\nПроверка скобок:");

        System.out.println("({[]}) : " +
                BracketValidator.isBalanced("({[]})"));

        System.out.println("([)]   : " +
                BracketValidator.isBalanced("([)]"));

        System.out.println("{[}    : " +
                BracketValidator.isBalanced("{[}"));


        support.addTicket(new Ticket(103, 3));
        support.addTicket(new Ticket(101, 1));
        support.addTicket(new Ticket(105, 5));
        support.addTicket(new Ticket(102, 2));
        support.addTicket(new Ticket(104, 4));

        support.printTickets();

        support.processTickets();

        support.demonstrateEmptyQueue();
    }
}