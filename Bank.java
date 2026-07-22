import java.util.Scanner;

  public class bank {
      public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in);

          String accountHolder = "John Doe";
          int accountNumber = 1001;
          double balance = 0.0;

          int choice;

          do {
              System.out.println("\n===== Bank Menu =====");
              System.out.println("1. Deposit");
              System.out.println("2. Withdraw");
              System.out.println("3. Check Balance");
              System.out.println("0. Exit");
              System.out.print("Enter choice: ");
              choice = scanner.nextInt();

              switch (choice) {
                  case 1:
                      System.out.print("Enter deposit amount: ");
                      double deposit = scanner.nextDouble();
                      balance += deposit;
                      System.out.printf("Deposited: %.2f%n", deposit);
                      System.out.printf("Current Balance: %.2f%n", balance);
                      break;

                  case 2:
                      System.out.print("Enter withdrawal amount: ");
                      double withdraw = scanner.nextDouble();
                      if (withdraw > balance) {
                          System.out.println("Insufficient Funds");
                      } else {
                          balance -= withdraw;
                          System.out.printf("Withdrawn: %.2f%n", withdraw);
                          System.out.printf("Current Balance: %.2f%n", balance);
                      }
                      break;

                  case 3:
                      System.out.printf("Current Balance: %.2f%n", balance);
                      break;

                  case 0:
                      System.out.printf("%nThank you, %s%n%n", accountHolder);
                      System.out.println("Account Number: " + accountNumber);
                      System.out.printf("Final Balance: %.2f%n", balance);
                      break;

                  default:
                      System.out.println("Invalid option. Try again.");
              }

          } while (choice != 0);

          scanner.close();
      }
  }
