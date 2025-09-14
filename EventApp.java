import java.util.Scanner;

public class EventApp {
    public static void main(String[] args) {
        EventDAO dao = new EventDAO();
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Add Event");
        System.out.println("2. View Events");
        System.out.println("3. Add Attendee");
        System.out.println("4. View Attendees for Event");
        System.out.print("Choose: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        if (choice == 1) {
            System.out.print("Enter event name: ");
            String name = sc.nextLine();
            System.out.print("Enter date (yyyy-mm-dd): ");
            String date = sc.nextLine();
            System.out.print("Enter location: ");
            String location = sc.nextLine();
            System.out.print("Enter description: ");
            String description = sc.nextLine();

            dao.addEvent(name, date, location, description);
        } 
        else if (choice == 2) {
            for (String event : dao.getAllEvents()) {
                System.out.println(event);
            }
        } 
        else if (choice == 3) {
    System.out.println("\nAvailable Events:");
    for (String event : dao.getAllEvents()) {
        System.out.println(event);
    }

    System.out.print("Enter event ID to register attendee: ");
    int eventId = sc.nextInt();
    sc.nextLine();
    System.out.print("Enter attendee name: ");
    String name = sc.nextLine();
    System.out.print("Enter attendee email: ");
    String email = sc.nextLine();

    dao.addAttendee(eventId, name, email);
}

        else if (choice == 4) {
            System.out.print("Enter event ID: ");
            int eventId = sc.nextInt();
            dao.getAttendeesByEvent(eventId);
        } 
        else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
