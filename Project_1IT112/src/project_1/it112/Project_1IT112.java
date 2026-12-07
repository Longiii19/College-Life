/*
 * KADYAN CORP BANKING SYSTEM (KCBS)
 *
 * Array-Based Banking System using CRUD Operations
 *
 * Features:
 * - Account Registration
 * - Login Authentication
 * - Deposit
 * - Withdraw
 * - Balance Inquiry
 * - Loan Calculator
 * - Register New Account
 * - Update Password
 * - Delete Account
 *
 * CRUD Operations:
 * Create - Register New Account
 * Read   - View Accounts
 * Update - Update Password
 * Delete - Delete Account
 *
 * Developed for IT112 Final Project
 */
package project_1.it112;

import java.util.Scanner;

public class Project_1IT112 {

    public static void main(String[] args) {
        // Reads all menu choices and account data from the user.
        Scanner me = new Scanner(System.in);

        // Arrays used to store account information
        // The same index belongs to the same account
        // Example:
        // usernames[0], passwords[0], balances[0]
        // An array is like a numbered list. Each index starts at 0.
        // Each array below stores 100 items, with indexes 0 through 99.
        String[] usernames = new String[100];
        String[] passwords = new String[100];
        int[] balances = new int[100];

        // Tracks the number of accounts currently stored in the arrays.
        // count is also the next empty index when registering an account.
        int count = 0;
        System.out.println("\nWELCOME TO KADYAN CORP BANKING SYSTEM (KCBS)");
        System.out.println("=== KCBS REGISTER ===");

        // Prompt for a username until a non-empty value is entered.
        while (true) {

            System.out.print("Create Username: ");
            usernames[count] = me.nextLine();

            // Trim only for validation so the entered username is preserved.
            if (usernames[count].trim().isEmpty()) {
                System.out.println("Username cannot be empty!");
                // continue restarts the nearest while loop immediately.
                // It skips the "break" below and asks for the username again.
                continue;
            }

            break;
        }

        // Prompt for a password until it is valid and not duplicated.
        while (true) {

            System.out.print("Create Password: ");
            passwords[count] = me.nextLine();

            if (passwords[count].trim().isEmpty()) {
                System.out.println("Password cannot be empty!");
                continue;
            }

            // Prevent duplicate username and password combinations
            boolean duplicateCredentials = false;

            // Compare the proposed credentials with every existing account.
            for (int i = 0; i < count; i++) {

                if (usernames[count].equals(usernames[i]) &&
                    passwords[count].equals(passwords[i])) {

                    duplicateCredentials = true;
                    break;
                }
            }

            if (duplicateCredentials) {
                System.out.println("An account with the same username and password already exists!");
                continue;
            }

            // break stops this while loop because valid credentials were entered.
            break;
        }

        // Give the newly registered account an initial balance.
        balances[count] = 10000;

        // Reserve the next array index for another account.
        count++;

        System.out.println("Registration Successful!");

        // Keep the system open until the user exits or deletes an account.
        while (true) {

            // Stores the location of the currently logged-in account.
            // Example:
            // loggedInIndex = 2 means the account data is stored in
            // usernames[2], passwords[2], and balances[2].
            // -1 means no account is logged in yet.
            int loggedInIndex = -1;

            // LOGIN SYSTEM
            // Searches all stored accounts for matching credentials
            while (true) {

                System.out.println("\n=== KCBS LOGIN ===");

                System.out.print("Enter Username: ");
                String loginName = me.nextLine();

                if (loginName.trim().isEmpty()) {
                    System.out.println("Username cannot be empty!");
                    continue;
                }

                System.out.print("Enter Password: ");
                String loginPassword = me.nextLine();

                if (loginPassword.trim().isEmpty()) {
                    System.out.println("Password cannot be empty!");
                    continue;
                }

                // Determines whether a matching account was found during login
                boolean found = false;

                // Check every account and save the matching array index.
                // This index connects the login to the correct username,
                // password, and balance throughout the menu operations.
                for (int i = 0; i < count; i++) {

                    // equals() compares text exactly. For example,
                    // "Long" and "long" are considered different.
                    if (loginName.equals(usernames[i])
                            && loginPassword.equals(passwords[i])) {

                        // remember which account was logged in
                        loggedInIndex = i;
                        found = true;
                        break;
                    }
                }

                if (found) {
                    System.out.println("\nWelcome "
                                    + usernames[loggedInIndex]
                                    + " to Kadyan Corp Banking System (KCBS)");
                    break;
                } else {
                    System.out.println("Incorrect Username or Password!");
                }
            }

            // MAIN KCBS MENU
            // Provides access to all KCBS transactions
            while (true) {

                System.out.println("\n===== KCBS MAIN MENU =====");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Balance Inquiry");
                System.out.println("4. Loan");
                System.out.println("5. Register New Account");
                System.out.println("6. View Accounts");
                System.out.println("7. Update Password");
                System.out.println("8. Delete Account");
                System.out.println("9. Exit");

                System.out.print("\nEnter Choice: ");

                // Validate menu input to ensure numbers only
                if (!me.hasNextInt()) {
                    System.out.println("Please enter numbers only!");
                    // next() removes the invalid text so the menu loop can
                    // ask for a valid integer again.
                    me.next();
                    continue;
                }

                // Stores the user's selected menu option
                // nextInt() reads the number, while nextLine() removes
                // the leftover Enter key from the input.
                int option = me.nextInt();
                me.nextLine();

                // switch sends the program to the case matching option.
                // For example, entering 1 executes all code under case 1.
                switch (option) {

                    // DEPOSIT
                    // Adds money to the logged-in user's balance
                    case 1:

                        while (true) {

                            System.out.print("Enter amount to deposit: ");

                            // Keep asking until the input is an integer.
                            if (!me.hasNextInt()) {
                                System.out.println("Please enter numbers only!");
                                me.next();
                                continue;
                            }

                            int deposit = me.nextInt();
                            me.nextLine();

                            // Deposits must be greater than zero
                            if (deposit > 0) {

                                // Add deposited amount to current balance
                                balances[loggedInIndex] += deposit;

                                System.out.println("Deposit Successful!");
                                System.out.println("New Balance: "
                                        + balances[loggedInIndex]);
                                break;

                            } else {

                                System.out.println("Invalid Amount!");
                            }
                        }

                        break;

                    // WITHDRAW
                    // Removes money if sufficient balance is available
                    case 2:

                        while (true) {
                            System.out.print("Enter amount to withdraw: ");

                            // Reject non-numeric input before reading the amount.
                            if (!me.hasNextInt()) {
                                System.out.println("Please enter numbers only!");
                                me.next();
                                continue;
                            }

                            int withdrawal = me.nextInt();
                            me.nextLine();

                            // Withdrawals must be greater than zero
                            if (withdrawal <= 0) {

                                System.out.println("Invalid Amount!");

                            // Check if account has sufficient funds
                            } else if (withdrawal <= balances[loggedInIndex]) {

                                // Deduct withdrawal amount from current balance
                                balances[loggedInIndex] -= withdrawal;

                                System.out.println("Withdrawal Successful!");
                                System.out.println("Remaining Balance: "
                                        + balances[loggedInIndex]);
                                break;

                            } else {

                                System.out.println("Insufficient Balance!");
                            }
                        }
                        break;

                    // BALANCE INQUIRY
                    // Displays the current account balance
                    case 3:

                        System.out.println("Current Balance: "
                                + balances[loggedInIndex]);

                        break;

                    // LOAN CALCULATOR
                    // Calculates interest, total payment, and monthly payment
                    case 4:

                        while (true) {
                            System.out.println("=== LOAN ===");

                            System.out.print("Enter Amount: ");

                            // Validate the numeric loan amount and then the term.
                            if (!me.hasNextInt()) {
                                System.out.println("Please enter numbers only!");
                                me.next();
                                continue;
                            }

                            int loan = me.nextInt();

                            System.out.print("Enter Years: ");

                            if (!me.hasNextInt()) {
                                System.out.println("Please enter numbers only!");
                                me.next();
                                continue;
                            }

                            int years = me.nextInt();
                            me.nextLine();

                            if (loan <= 0 || years <= 0) {
                                System.out.println("Invalid Amount or Years!");
                                continue;
                            }

                            double interest;

                            // Select the interest rate by loan amount range.
                            // Larger loans receive a higher interest percentage.
                            if (loan >= 100000) {
                                interest = 0.10;
                            } else if (loan >= 50000) {
                                interest = 0.05;
                            } else if (loan >= 25000) {
                                interest = 0.03;
                            } else if (loan >= 15000) {
                                interest = 0.02;
                            } else {
                                interest = 0.01;
                            }

                            // Calculate loan interest, total amount to pay,
                            // and monthly payment based on the selected term.
                            double totalInterest = loan * interest * years;
                            double totalPayment = loan + totalInterest;
                            double monthlyPayment = totalPayment / (years * 12);

                            System.out.println("\n=== LOAN DETAILS ===");
                            System.out.println("Loan Amount: " + loan);
                            System.out.println("Years: " + years);
                            System.out.println("Interest Rate: " + (interest * 100) + "%");
                            System.out.printf("Total Interest: %.2f%n", totalInterest);
                            System.out.printf("Total Payment: %.2f%n", totalPayment);
                            System.out.printf("Monthly Payment: %.2f%n", monthlyPayment);

                            break;
                        }
                        break;

                    // CREATE ACCOUNT (CRUD - CREATE)
                    // Registers a new account and stores it in the arrays
                    case 5:

                        // Stop before writing past the fixed 100-account array.
                        if (count >= usernames.length) {
                            System.out.println("Maximum users reached!");
                            break;
                        }

                        while (true) {

                            System.out.print("Create Username: ");
                            usernames[count] = me.nextLine();

                            if (usernames[count].trim().isEmpty()) {
                                System.out.println("Username cannot be empty!");
                                continue;
                            }

                            break;
                        }

                        // Validate the new account password and credentials.
                        while (true) {

                            System.out.print("Create Password: ");
                            passwords[count] = me.nextLine();

                            if (passwords[count].trim().isEmpty()) {
                                System.out.println("Password cannot be empty!");
                                continue;
                            }

                            // Assume the credentials are unique until a match is found.
                            boolean duplicateCredentials = false;

                            for (int i = 0; i < count; i++) {

                                if (usernames[count].equals(usernames[i]) &&
                                        passwords[count].equals(passwords[i])) {

                                    duplicateCredentials = true;
                                    break;
                                }
                            }

                            // Prevent users from creating identical credentials
                            if (duplicateCredentials) {
                                System.out.println(
                                    "An account with the same username and password already exists!");
                                continue;
                            }

                            break;
                        }

                        // Store the account's starting balance in the same index.
                        balances[count] = 10000;
                        count++;

                        System.out.println("New Account Registered!");

                        break;

                    // READ ACCOUNTS (CRUD - READ)
                    // Shows all registered accounts for CRUD
                    case 6:

                        System.out.println("\n=== ACCOUNT LIST ===");

                        for (int i = 0; i < count; i++) {

                            System.out.println("Account #" + (i + 1));
                            System.out.println("Username: "
                                    + usernames[i]);
                            System.out.println("Balance: "
                                    + balances[i]);
                            System.out.println();
                        }

                        break;

                    // UPDATE PASSWORD (CRUD - UPDATE)
                    // Changes the password of the current account
                    case 7:

                        while (true) {

                            System.out.print("Enter New Password: ");
                            String newPassword = me.nextLine();

                            if (newPassword.trim().isEmpty()) {
                                System.out.println("Password cannot be empty!");
                                continue;
                            }

                            // Check for the same username/password pair on another account.
                            boolean duplicateCredentials = false;

                            for (int i = 0; i < count; i++) {

                                if (i != loggedInIndex &&
                                    usernames[loggedInIndex].equals(usernames[i]) &&
                                    newPassword.equals(passwords[i])) {

                                    duplicateCredentials = true;
                                    break;
                                }
                            }

                            // Prevent duplicate credentials after password update
                            if (duplicateCredentials) {
                                System.out.println(
                                    "Another account already uses this username and password combination!");
                                continue;
                            }

                            passwords[loggedInIndex] = newPassword;

                            System.out.println("Password Updated Successfully!");
                            break;
                        }

                        break;

                    // DELETE ACCOUNT (CRUD - DELETE)
                    // Removes an account and shifts remaining records left
                    case 8:

                        System.out.print("Are you sure? (Y/N): ");
                        String confirm = me.nextLine();

                        if (confirm.equalsIgnoreCase("Y")) {

                            // Overwrite the deleted slot by shifting later accounts left.
                            // This keeps every account's username, password, and balance
                            // aligned at the same array index.
                            for (int i = loggedInIndex; i < count - 1; i++) {
                                usernames[i] = usernames[i + 1];
                                passwords[i] = passwords[i + 1];
                                balances[i] = balances[i + 1];
                            }

                            // null means the string array has no username or password.
                            // It marks the unused slot after the last account.
                            // Deleting a number slot is not needed because int values
                            // start at 0 if no account is stored there.
                            usernames[count - 1] = null;
                            passwords[count - 1] = null;
                            balances[count - 1] = 0;

                            // Reduce account count after removing an account
                            count--;

                            System.out.println("Account Deleted Successfully!");
                            System.out.println("Thank You For Using Kadyan Corp Banking System (KCBS)!");

                            // close() releases the keyboard/input resource.
                            me.close();
                            // return ends main() immediately, so the program exits.
                            return;
                        }

                        // break inside switch ends only the switch statement.
                        // The outer menu loop then shows the menu again.
                            
                        System.out.println("Deletion Cancelled.");
                        break;

                    // Exit the Program
                    case 9:

                        System.out.println("Thank You For Using Kadyan Corp Banking System (KCBS)!");

                        me.close();
                        return;

                    default:

                        System.out.println("Invalid Choice!");
                }
            }
        }
    }
}