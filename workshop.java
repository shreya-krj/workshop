package workshop.workshop;

import java.util.Scanner;

// Step 1: Common Target Interface
interface PaymentProcessor {
    void pay(double amount);
}

// Step 2: Incompatible PayPal API
class PayPalAPI {
    public void makePayment(double amountInUSD) {
        System.out.println("[PayPal] Payment of $" + amountInUSD + " processed successfully via PayPal!");
    }
}

// Step 3: Incompatible Stripe API
class StripeAPI {
    public void processStripePayment(double amountInUSD) {
        System.out.println("[Stripe] Payment of $" + amountInUSD + " completed using Stripe!");
    }
}

// Step 4: Adapters

class PayPalAdapter implements PaymentProcessor {
    private PayPalAPI paypal;

    public PayPalAdapter(PayPalAPI paypal) {
        this.paypal = paypal;
    }

    @Override
    public void pay(double amount) {
        paypal.makePayment(amount);
    }
}

class StripeAdapter implements PaymentProcessor {
    private StripeAPI stripe;

    public StripeAdapter(StripeAPI stripe) {
        this.stripe = stripe;
    }

    @Override
    public void pay(double amount) {
        stripe.processStripePayment(amount);
    }
}

// Step 5: Client class
public class PaymentSystemDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PaymentProcessor processor = null;

        while (true) {
            System.out.println("\n===== PAYMENT SYSTEM MENU =====");
            System.out.println("1. Use PayPal");
            System.out.println("2. Use Stripe");
            System.out.println("3. Make Payment");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            String choiceInput = sc.nextLine(); // safer input
            int choice;

            try {
                choice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Invalid input. Enter a number between 1-4.");
                continue;
            }

            switch (choice) {
                case 1:
                    processor = new PayPalAdapter(new PayPalAPI());
                    System.out.println("[INFO] Switched to PayPal payment gateway.");
                    break;

                case 2:
                    processor = new StripeAdapter(new StripeAPI());
                    System.out.println("[INFO] Switched to Stripe payment gateway.");
                    break;

                case 3:
                    if (processor == null) {
                        System.out.println("[WARN] Please select a payment gateway first!");
                    } else {
                        System.out.print("Enter amount to pay (USD): ");
                        String amountInput = sc.nextLine();
                        double amount;
                        try {
                            amount = Double.parseDouble(amountInput);
                            if (amount <= 0) {
                                System.out.println("[ERROR] Amount must be positive.");
                                break;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("[ERROR] Invalid amount. Please enter a number.");
                            break;
                        }
                        processor.pay(amount);
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the Payment System!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("[ERROR] Invalid choice! Try again.");
            }
        }
    }
}
