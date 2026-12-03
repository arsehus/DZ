package registration;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RegistrationManager manager = new RegistrationManager();
        boolean running = true;
        while (running) {
            System.out.println("\n===== Event Registration System =====");
            System.out.println("1. Add registration");
            System.out.println("2. Show all registrations");
            System.out.println("3. Find registration by ID");
            System.out.println("4. Delete registration by ID");
            System.out.println("5. Show registrations for an event");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Full name: ");
                        String fullName = scanner.nextLine();
                        System.out.print("Email: ");
                        String email = scanner.nextLine();
                        System.out.print("Student group: ");
                        String group = scanner.nextLine();
                        System.out.println("Select event:");
                        System.out.println("1. Web Design Workshop");
                        System.out.println("2. JavaScript Quiz");
                        System.out.println("3. IT Career Talk");
                        int eventChoice = Integer.parseInt(scanner.nextLine());
                        String eventTitle = "";
                        switch (eventChoice){
                            case 1:
                                eventTitle = "Web Design Workshop";
                                break;
                            case 2:
                                eventTitle = "JavaScript Quiz";
                                break;
                            case 3:
                                eventTitle = "IT Career Talk";
                                break;
                            default:
                                System.out.println("Invalid event choice.");
                                continue;
                        }
                        System.out.println(
                                manager.addRegistration(
                                        fullName,
                                        email,
                                        group,
                                        eventTitle
                                )
                        );
                        break;
                    case 2:
                        manager.displayRegistration();
                        break;
                    case 3:
                        System.out.print("Enter ID: ");
                        int searchId = Integer.parseInt(scanner.nextLine());
                        System.out.println(manager.searchRegistration(searchId));
                        break;
                    case 4:
                        System.out.print("Enter ID: ");
                        int deleteId = Integer.parseInt(scanner.nextLine());
                        System.out.println(manager.deleteRegistration(deleteId));
                        break;
                    case 5:
                        System.out.println("Select event:");
                        System.out.println("1. Web Design Workshop");
                        System.out.println("2. JavaScript Quiz");
                        System.out.println("3. IT Career Talk");
                        int eventNumber = Integer.parseInt(scanner.nextLine());
                        String selectedEvent = "";
                        switch (eventNumber) {
                            case 1:
                                selectedEvent = "Web Design Workshop";
                                break;
                            case 2:
                                selectedEvent = "JavaScript Quiz";
                                break;
                            case 3:
                                selectedEvent = "IT Career Talk";
                                break;
                            default:
                                System.out.println("Invalid event choice.");
                                continue;
                        }
                        System.out.println(
                                manager.eventRegistrations(selectedEvent)
                        );
                        break;
                    case 0:
                        running = false;
                        System.out.println("Program terminated.");
                        break;
                    default:
                        System.out.println("Invalid menu option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
        scanner.close();
    }
}