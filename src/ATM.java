
import java.util.Scanner;
public class ATM {
    public static void main(String[] args) {
        int pin = 1234;
        double Balance = 5000, withdraw, deposit;
        System.out.println("");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your pin:  ");
        int userPin = scanner.nextInt();
        /*validation of user*/
        if (pin == userPin) {


            while (true) {
                System.out.println("welcome to the ATM");
                System.out.println("-----MENU----");

                System.out.println("1.withdraw ");
                System.out.println("2.deposit");
                System.out.println("3.check balance");
                System.out.println("choose an option");
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to be withdrawn:");
                        withdraw = scanner.nextInt();

                        if (Balance >= withdraw) {
                            Balance -= withdraw;
                            System.out.println("withdrawal successful");
                            System.out.println("your account balance is    Ksh." + Balance);

                        } else {
                            System.out.println("insufficient  funds to complete this transaction");
                        }
                        break;
                    case 2:
                        System.out.print("enter amount to be deposited");
                        deposit= scanner.nextInt();
                        if (deposit > 50) {
                            Balance += deposit;
                            System.out.println("successfully deposited");
                            System.out.println("your account balance is:  KSH." + Balance);

                        } else {
                            System.out.println("cannot deposit less than sh.50");

                        }
                        break;
                    case 3:
                        System.out.println("your account balance is   KSH." + Balance);
                    default:
                        System.out.println("invalid option please try again");
                        System.exit(0);
                }


            }
        } else {
            System.out.println("invalid pin");

        }

        
        System.exit(0);
    }
}
