# AscentLabs_Java_Task4

A console-based Hostel / Mess Bill Splitter written in Java for Task 4 of my Ascent Labs Java Internship.

## What it does
- Logs shared expenses as `Expense` objects inside an `ArrayList<Expense>`.
- Tracks each roommate's net credit or debt inside a `HashMap<String, Double>` where all balances sum to `0.00`.
- Supports splitting expenses equally across the whole group or only among specific roommates.
- Computes a who-owes-whom settlement plan using the fewest possible payments.

## How to run
1. Clone this repository:
```bash
git clone [https://github.com/SUMITGUPTA50/AscentLabs_Java_Task4.git](https://github.com/SUMITGUPTA50/AscentLabs_Java_Task4.git)
cd AscentLabs_Java_Task4
Compile and run:

Bash
javac MessSplit.java
java MessSplit
Sample Output
Plaintext
--- Welcom to Hostel Mess Bill Splitter ---
How many roommates in mess group: 3
Enter name of roommate 1: Amit
Enter name of roommate 2: Rohan
Enter name of roommate 3: Sagar

1. Add new mess expence
2. Show all logged expences
3. Show net balence of everyone
4. Who owes whom (Fewest payments)
5. Exit
Enter your choise: 1
Roommates: [Amit, Rohan, Sagar]
Who paid the bill: Amit
Enter amout paid: 600
What was it for (e.g. Milk, Tiffin, Gas): Groceries
Split equally among all? (y/n): y
Expence added succesfully!

Enter your choise: 3

--- Net Balence Summary ---
Amit gets back: +Rs 400.00
Rohan owes: -Rs 200.00
Sagar owes: -Rs 200.00
Sum check (must be 0.00): 0.00

Enter your choise: 4

--- Who Owes Whom (Final Settlement) ---
Rohan pays Rs 200.00 to Amit
Sagar pays Rs 200.00 to Amit

Enter your choise: 5
Closing Mess Bill Splitter, bye!
