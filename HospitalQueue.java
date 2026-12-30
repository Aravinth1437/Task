import java.util.Scanner;
class Node {
    int id;
    Node next;
    Node(int id) {
        this.id = id;
        next = null;
    }
}
public class HospitalQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node head = null;
        while (true) {
            System.out.println("\n1.Emergency Registration");
            System.out.println("2.Normal Registration");
            System.out.println("3.Patient Discharge");
            System.out.println("4.Search Patient");
            System.out.println("5.Display Queue");
            System.out.println("6.Exit");
            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            if (ch == 1 || ch == 2) {
                System.out.print("Enter Patient ID: ");
                int id = sc.nextInt();
                Node newNode = new Node(id);
                if (ch == 1) {
                    newNode.next = head;
                    head = newNode;
                    System.out.println("Emergency Patient Registered Successfully");
                } else {
                    if (head == null)
                        head = newNode;
                    else {
                        Node temp = head;
                        while (temp.next != null)
                            temp = temp.next;
                        temp.next = newNode;
                    }
                    System.out.println("Patient Registered Successfully");
                }
            }

            else if (ch == 3) {
                System.out.print("Enter Patient ID: ");
                int id = sc.nextInt();

                if (head == null) {
                    System.out.println("No Patients Available");
                } else if (head.id == id) {
                    head = head.next;
                    System.out.println("Patient Discharged Successfully");
                } else {
                    Node temp = head;

                    while (temp.next != null && temp.next.id != id)
                        temp = temp.next;

                    if (temp.next == null)
                        System.out.println("Patient Not Found");
                    else {
                        temp.next = temp.next.next;
                        System.out.println("Patient Discharged Successfully");
                    }
                }
            }

            else if (ch == 4) {
                System.out.print("Enter Patient ID: ");
                int id = sc.nextInt();

                Node temp = head;
                int pos = 1;

                while (temp != null && temp.id != id) {
                    temp = temp.next;
                    pos++;
                }

                if (temp == null)
                    System.out.println("Patient Not Found");
                else {
                    System.out.println("Patient Found!");
                    System.out.println("Patient ID: " + id);
                    System.out.println("Queue Position: " + pos);
                }
            }

            else if (ch == 5) {
                if (head == null)
                    System.out.println("No Patients Available");
                else {
                    Node temp = head;
                    System.out.println("Current Patient Queue:");

                    while (temp != null) {
                        System.out.print(temp.id + " -> ");
                        temp = temp.next;
                    }
                    System.out.println("NULL");
                }
            }

            else if (ch == 6) {
                System.out.println("Thank You!");
                break;
            }

            else
                System.out.println("Invalid Choice");
        }
    }
}
