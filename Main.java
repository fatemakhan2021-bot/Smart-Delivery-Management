import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Parcel> list = new ArrayList<>();
        int id = 101;

        while (true) {
            System.out.println("\n1. Book Parcel  2. View All  3. Track  4. Update Status  5. Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Receiver Name: ");
                String name = sc.nextLine();
                System.out.print("City (Sylhet/Other): ");
                String city = sc.nextLine();
                System.out.print("Weight (kg): ");
                double w = sc.nextDouble();
                System.out.print("Type (1=Standard, 2=Fragile): ");
                int type = sc.nextInt();

                String tid = "TRK" + id++;
                Parcel p = (type == 2) ? new FragileParcel(tid, name, city, w) : new StandardParcel(tid, name, city, w);
                
                list.add(p);
                System.out.println("Booked! ID: " + tid + " | Charge: " + p.calculateDeliveryCharge() + " Tk");

            } else if (ch == 2) {
                for (Parcel p : list) {
                    System.out.println(p.getTrackingId() + " | " + p.getReceiverName() + " | " + p.getDestinationCity() + " | " + p.calculateDeliveryCharge() + " Tk | " + p.getStatus());
                }

            } else if (ch == 3) {
                System.out.print("Enter ID: ");
                String tid = sc.nextLine();
                for (Parcel p : list) {
                    if (p.getTrackingId().equalsIgnoreCase(tid)) {
                        System.out.println("Receiver: " + p.getReceiverName() + " | Status: " + p.getStatus());
                    }
                }

            } else if (ch == 4) {
                System.out.print("Enter ID: ");
                String tid = sc.nextLine();
                for (Parcel p : list) {
                    if (p.getTrackingId().equalsIgnoreCase(tid)) {
                        System.out.print("New Status: ");
                        p.setStatus(sc.nextLine());
                        System.out.println("Updated!");
                    }
                }

            } else if (ch == 5) {
                break;
            }
        }
        sc.close();
    }
                  }
