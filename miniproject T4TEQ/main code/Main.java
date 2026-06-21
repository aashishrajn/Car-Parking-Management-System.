import methods.*;
import java.util.*;

class Main {
    public static void main(String[] args){

        dbc db = new dbc();
        db.connect();

        Scanner sc = new Scanner(System.in);
        int choice;

        while (true){

            System.out.println("\n1. Add Vehicle");
            System.out.println("2. Delete Vehicle");
            System.out.println("3. Update Vehicle");
            System.out.println("4. Search by Ticket Number");
            System.out.println("5. Search by Vehicle Number");
            System.out.println("6. Search by Phone Number");
            System.out.println("7. Search by Owner Name");
            System.out.println("8. Exit");
            System.out.println();

            try {
                 choice = sc.nextInt(); 
            } 
            catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 8.");
                sc.next();
                continue;
            }
            switch (choice){

                case 1:
                    System.out.println("Enter Ticket Number: ");
                    String t_no = sc.next();

                    System.out.println("Enter Vehicle Number: ");
                    String vno = sc.next();

                    System.out.println("Enter Owner Name: ");
                    String owner_name = sc.next();

                    System.out.println("Enter Phone Number: ");
                    String ph_no = sc.next();

                    System.out.println("Enter Date: ");
                    String date = sc.next();

                    System.out.println("Enter Time: ");
                    String time = sc.next();

                    db.add(t_no, vno, owner_name, ph_no, date, time);

                    System.out.println("Vehicle added successfully.");
                    System.out.println("Rows Affected: " + 1);
                    System.out.println();
                    break;

                case 2:
                    System.out.println("Enter Ticket Number to Delete: ");
                    String t_no_del = sc.next();
                    System.out.println("Are you sure you want to delete ticket " + t_no_del + "? (yes/no)");
                    String confirmation = sc.next();

                    if (confirmation.equalsIgnoreCase("yes")) {
                        db.delete(t_no_del);
                        System.out.println("Vehicle deleted successfully.");
                        System.out.println("Rows Affected: " + 1);
                    } else {
                        System.out.println("Delete operation cancelled.");
                    }
                    System.out.println();
                    break;

                case 3:
                    System.out.println("Enter Ticket Number to Update: ");
                    String t_no_upd = sc.next();

                    db.details_from_ticket(t_no_upd);

                    System.out.println("Enter New Vehicle Number: ");
                    String vno_upd = sc.next();

                    System.out.println("Enter New Owner Name: ");
                    String owner_name_upd = sc.next();

                    System.out.println("Enter New Phone Number: ");
                    String ph_no_upd = sc.next();

                    System.out.println("Enter New Date: ");
                    String date_upd = sc.next();

                    System.out.println("Enter New Time: ");
                    String time_upd = sc.next();

                    db.update(t_no_upd, vno_upd, owner_name_upd, ph_no_upd, date_upd, time_upd);

                    System.out.println("Vehicle updated successfully.");
                    System.out.println("Rows Affected: " + 1);
                    System.out.println();
                    break;

                case 4:
                    System.out.println("Enter Ticket Number to View Details: ");
                    String t_no_view = sc.next();
                    System.out.println();

                    if (t_no_view.trim().isEmpty()) {
                        System.out.println("Ticket number cannot be empty.");
                        break;
                    }
                    else {
                        System.out.println("Fetching details for ticket: " + t_no_view+ "...");
                        db.details_from_ticket(t_no_view);
                    }
                    System.out.println();
                    break;

                case 5:
                    System.out.println("Enter Vehicle Number to Search: ");
                    String vno_search = sc.next();
                    db.search_by_vehicle_number(vno_search);
                    System.out.println();
                    break;

                case 6:
                    System.out.println("Enter Phone Number to Search: ");
                    String ph_no_search = sc.next();
                    db.search_by_phone_number(ph_no_search);
                    System.out.println();
                    break;

                case 7:
                    System.out.println("Enter Owner Name to Search: ");
                    String owner_name_search = sc.next();
                    db.search_by_name(owner_name_search);
                    System.out.println();
                    break;

                case 8:
                    db.close();
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
                    continue;
            }
        }
    }
}