import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Expense {
    private String paidBy;
    private double cost;
    private String title;
    private ArrayList<String> splitUsers;

    public Expense(String paidBy, double cost, String title, ArrayList<String> splitUsers) {
        this.paidBy = paidBy;
        this.cost = cost;
        this.title = title;
        this.splitUsers = splitUsers; }

    public String getPaidBy() {
        return paidBy;
    }

    public double getCost() {
        return cost; }

    public String getTitle() {
        return title;   }

    public ArrayList<String> getSplitUsers() {
        return splitUsers;
    }
}

public class MessSplit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> members = new ArrayList<>();
        ArrayList<Expense> expList = new ArrayList<>();

        System.out.println("--- Welcom to Hostel Mess Bill Splitter ---");
        System.out.print("How many roommates in mess group: ");
        int totalMem = 0;
        try {
            totalMem = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            totalMem = 3;
            System.out.println("Invalid no, taking default 3 roommates.");
        }

        if (totalMem < 2) {
            totalMem = 2;
            System.out.println("Minimum 2 roommates needed, setting to 2.");
        }

        for (int i = 1; i <= totalMem; i++) {
            System.out.print("Enter name of roommate " + i + ": ");
            String nm = sc.nextLine().trim();
            if (nm.isEmpty()) {
                nm = "Member" + i;
            }
            members.add(nm);
        }

        boolean runLoop = true;
        while (runLoop) {
            System.out.println("\n1. Add new mess expence");

            System.out.println("2. Show all logged expences");
            System.out.println("3. Show net balence of everyone");

            System.out.println("4. Who owes whom (Fewest payments)");
            System.out.println("5. Exit");
            System.out.print("Enter your choise: ");

            String ch = sc.nextLine().trim();

            if (ch.equals("1")) {
                addExpense(sc, members, expList);
            } else if (ch.equals("2")) {
                showExpenses(expList);
            } else if (ch.equals("3")) {
                HashMap<String, Double> balMap = updateBalances(members, expList);
                showBalances(members, balMap);
            } else if (ch.equals("4")) {
                HashMap<String, Double> balMap = updateBalances(members, expList);
                settleBills(members, balMap);
            } else if (ch.equals("5")) {
                runLoop = false;
                System.out.println("Closing Mess Bill Splitter, bye!");
            } else {
                System.out.println("Wrong choise, enter 1 to 5 only.");
            }
        }

        sc.close();
    }

    // Logs a new expense into ArrayList
    public static void addExpense(Scanner sc, ArrayList<String> members, ArrayList<Expense> expList) {
        System.out.println("Roommates: " + members);

        System.out.print("Who paid the bill: ");
        String payer = findMemberName(members, sc.nextLine().trim());

        if (payer == null) {
            System.out.println("Name not found in group! Check spelling and try again.");
            return;  }

        System.out.print("Enter amout paid: ");
        double amt = 0;
        try {
            amt = Double.parseDouble(sc.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Invalid amout entered.");
            return;       }

        if (amt <= 0) {
            System.out.println("Amout must be greater than 0.");
            return;
        }

        System.out.print("What was it for (e.g. Milk, Tiffin, Gas): ");
        String item = sc.nextLine().trim();
        if (item.isEmpty()) {
            item = "Mess Item";
        }

        System.out.print("Split equally among all? (y/n): ");
        String ans = sc.nextLine().trim();

        ArrayList<String> involved = new ArrayList<>();
        if (ans.equalsIgnoreCase("y")) {
            involved.addAll(members);
        } else {
            System.out.println("Type names separated by comma (e.g. Rohan, Amit): ");
            String[] rawNames = sc.nextLine().split(",");
            for (String r : rawNames) {
                String valid = findMemberName(members, r.trim());
                if (valid != null && !involved.contains(valid)) {
                    involved.add(valid);
                }
            }
            if (involved.isEmpty()) {
                System.out.println("No valid names given, splitting among everyone by default.");
                involved.addAll(members);
            }
        }

        expList.add(new Expense(payer, amt, item, involved));
        System.out.println("Expence added succesfully!");
    }

    // Splitting logic stored in HashMap<String, Double>
    public static HashMap<String, Double> updateBalances(ArrayList<String> members, ArrayList<Expense> expList) {
        HashMap<String, Double> balMap = new HashMap<>();

        for (String m : members) {
            balMap.put(m, 0.0);
        }

        for (Expense e : expList) {


            String payer = e.getPaidBy();
            double total = e.getCost();

            ArrayList<String> group = e.getSplitUsers();
            double perHead = total / group.size();

            // Payer gets full credit
            balMap.put(payer, balMap.get(payer) + total);

            // Each shared member gets their share deducted
            for (String person : group) {
                balMap.put(person, balMap.get(person) - perHead);
            }
        }

        return balMap;
    }

    public static void showExpenses(ArrayList<Expense> expList) {
        if (expList.isEmpty()) {


            System.out.println("No expences recorded yet.");
            return;  }


        System.out.println("\n--- All Mess Expences ---");
        for (int i = 0; i < expList.size(); i++) {
            Expense e = expList.get(i);
            System.out.printf("%d. %s paid Rs %.2f for %s (Split between: %s)\n",
                    (i + 1), e.getPaidBy(), e.getCost(), e.getTitle(), e.getSplitUsers());
        }}

    public static void showBalances(ArrayList<String> members, HashMap<String, Double> balMap) {
        System.out.println("\n--- Net Balence Summary ---");
        double totalCheck = 0.0;
        for (String m : members) {
            double val = balMap.get(m);
            totalCheck += val;
            if (val > 0.01) {
                System.out.printf("%s gets back: +Rs %.2f\n", m, val);
            } else if (val < -0.01) {

                System.out.printf("%s owes: -Rs %.2f\n", m, Math.abs(val));
            } else {

                System.out.printf("%s is all setteld (Rs 0.00)\n", m);
            }

        }
        System.out.printf("Sum check (must be 0.00): %.2f\n", totalCheck);
    }

    // Level-up extra: settles debts in minimum transactions
    public static void settleBills(ArrayList<String> members, HashMap<String, Double> balMap) {

        System.out.println("\n--- Who Owes Whom (Final Settlement) ---");

        HashMap<String, Double> temp = new HashMap<>(balMap);

        boolean anyPayment = false;

        while (true) {
            String maxCreditor = null;
            String maxDebtor = null;
            double maxGet = 0.0;
            double maxOwe = 0.0;

            for (String m : members) {
                double b = temp.get(m);
                if (b > maxGet) {
                    maxGet = b;
                    maxCreditor = m;
                }
                if (b < maxOwe) {
                    maxOwe = b;
                    maxDebtor = m; }
            }

            if (maxGet < 0.01 || Math.abs(maxOwe) < 0.01) {
                break;
            }

            double payAmt = Math.min(maxGet, Math.abs(maxOwe));
            System.out.printf("%s pays Rs %.2f to %s\n", maxDebtor, payAmt, maxCreditor);
            anyPayment = true;

            temp.put(maxCreditor, maxGet - payAmt);
            temp.put(maxDebtor, maxOwe + payAmt);
        }

        if (!anyPayment) {
            System.out.println("Everyone is already setteld up!");
        }
    }

    private static String findMemberName(ArrayList<String> members, String input) {
        for (String m : members) {
            if (m.equalsIgnoreCase(input)) {
                return m;
            }
        }
        return null; }
}