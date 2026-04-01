package blood;

import java.util.*;

// Donor class
class Donor {
    String name;
    int age;
    String bloodGroup;

    Donor(String name, int age, String bloodGroup) {
        this.name = name;
        this.age = age;
        this.bloodGroup = bloodGroup;
    }

    void display() {
        System.out.println("Name: " + name + " | Age: " + age + " | Blood Group: " + bloodGroup);
    }
}

// Main class
public class blooddonate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Donor> donors = new ArrayList<>();
        HashMap<String, Integer> stock = new HashMap<>();

        while (true) {

            System.out.println("\n========= BLOOD BANK MANAGEMENT SYSTEM =========");
            System.out.println("1. Add Donor");
            System.out.println("2. View Donors");
            System.out.println("3. Search Donor by Blood Group");
            System.out.println("4. Donate Blood");
            System.out.println("5. Request Blood");
            System.out.println("6. Display Stock");
            System.out.println("7. Exit");
            System.out.println("===============================================");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                // ADD DONOR
                case 1:
                    sc.nextLine(); // clear buffer

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    if (age < 18 || age > 65) {
                        System.out.println("Age must be between 18 and 65!");
                        break;
                    }

                    System.out.print("Enter Blood Group: ");
                    String bg = sc.next().toUpperCase();

                    List<String> validGroups = Arrays.asList(
                            "A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"
                    );

                    if (!validGroups.contains(bg)) {
                        System.out.println("Invalid Blood Group!");
                        break;
                    }

                    donors.add(new Donor(name, age, bg));
                    System.out.println("Donor added successfully!");
                    break;

                // VIEW DONORS
                case 2:
                    if (donors.isEmpty()) {
                        System.out.println("No donors available!");
                    } else {
                        System.out.println("Total Donors: " + donors.size());
                        for (Donor d : donors) {
                            d.display();
                        }
                    }
                    break;

                // SEARCH DONOR
                case 3:
                    System.out.print("Enter Blood Group to search: ");
                    String search = sc.next().toUpperCase();

                    boolean found = false;

                    for (Donor d : donors) {
                        if (d.bloodGroup.equalsIgnoreCase(search)) {
                            d.display();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No donors found for this blood group!");
                    }
                    break;

                // DONATE BLOOD
                case 4:
                    System.out.print("Enter Blood Group: ");
                    String donate = sc.next().toUpperCase();

                    stock.put(donate, stock.getOrDefault(donate, 0) + 1);
                    System.out.println("Blood donated successfully!");
                    break;

                // REQUEST BLOOD
                case 5:
                    System.out.print("Enter Blood Group: ");
                    String req = sc.next().toUpperCase();

                    if (stock.getOrDefault(req, 0) > 0) {
                        stock.put(req, stock.get(req) - 1);
                        System.out.println("Blood issued successfully!");
                    } else {
                        System.out.println("Blood not available!");
                    }
                    break;

                // DISPLAY STOCK
                case 6:
                    if (stock.isEmpty()) {
                        System.out.println("No blood stock available!");
                    } else {
                        System.out.println("Current Blood Stock:");
                        for (String key : stock.keySet()) {
                            System.out.println(key + " : " + stock.get(key));
                        }
                    }
                    break;

                // EXIT
                case 7:
                    System.out.println("Exiting system...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}