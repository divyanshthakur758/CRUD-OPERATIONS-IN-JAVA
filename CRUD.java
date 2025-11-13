import java.util.*;

public class CRUD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Integer, String> data = new HashMap<>();
        int id = 1;

        while (true) {
            System.out.println("\n1.Create  2.Read  3.Update  4.Delete  5.Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter name: ");
                    data.put(id, sc.nextLine());
                    System.out.println("Added with ID: " + id);
                    id++;
                }
                case 2 -> {
                    if (data.isEmpty()) System.out.println("No records.");
                    else data.forEach((k,v)-> System.out.println(k + " : " + v));
                }
                case 3 -> {
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt(); sc.nextLine();
                    if (!data.containsKey(uid)) System.out.println("Not found.");
                    else {
                        System.out.print("New name: ");
                        data.put(uid, sc.nextLine());
                        System.out.println("Updated.");
                    }
                }
                case 4 -> {
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();
                    if (data.remove(did) == null) System.out.println("Not found.");
                    else System.out.println("Deleted.");
                }
                case 5 -> { 
                    System.out.println("Exit.");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
