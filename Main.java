import java.util.ArrayList;
import java.util.Scanner;

public class StudentServices {
    static class Request {
        int id;
        String studentName;
        String serviceName;
        String status;

        Request(int id, String studentName, String serviceName, String status) {
            this.id = id;
            this.studentName = studentName;
            this.serviceName = serviceName;
            this.status = status;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Request> requests = new ArrayList<>();
        int nextId = 1;

        while (true) {
            System.out.println("\n--- Student Service Request Tracker ---");
            System.out.println("1. Add a new service request");
            System.out.println("2. Display all service requests");
            System.out.println("3. Update the status of a request");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                System.out.print("Student Name: ");
                String name = sc.nextLine().trim();
                if (name.isEmpty()) {
                    System.out.println("Error: Student name cannot be empty.");
                    continue;
                }

                System.out.print("Service Name: ");
                String service = sc.nextLine().trim();
                if (service.isEmpty()) {
                    System.out.println("Error: Service name cannot be empty.");
                    continue;
                }

                requests.add(new Request(nextId++, name, service, "Pending"));
                System.out.println("Request added successfully.");

            } else if (choice.equals("2")) {
                if (requests.isEmpty()) {
                    System.out.println("No requests found.");
                } else {
                    for (Request r : requests) {
                        System.out.println("ID: " + r.id + " | Student: " + r.studentName +
                                           " | Service: " + r.serviceName + " | Status: " + r.status);
                    }
                }

            } else if (choice.equals("3")) {
                System.out.print("Enter Request ID: ");
                String idInput = sc.nextLine().trim();
                int id;
                try {
                    id = Integer.parseInt(idInput);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid ID.");
                    continue;
                }

                boolean found = false;
                for (Request r : requests) {
                    if (r.id == id) {
                        System.out.print("New Status (Pending / In Progress / Completed): ");
                        String status = sc.nextLine().trim();
                        if (status.isEmpty()) {
                            System.out.println("Error: Status cannot be empty.");
                        } else {
                            r.status = status;
                            System.out.println("Status updated.");
                        }
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Request not found.");
                }

            } else if (choice.equals("4")) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid option.");
            }
        }
        sc.close();
    }
}
