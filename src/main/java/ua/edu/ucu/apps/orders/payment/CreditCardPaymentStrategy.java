package ua.edu.ucu.apps.orders.payment;

/** Pays by card: a 16-digit number (spaces allowed) that passes the Luhn check. */
public class CreditCardPaymentStrategy implements Payment {
    private static final int CARD_LENGTH = 16;

    private final boolean valid;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.valid = isValid(cardNumber);
    }

    static boolean isValid(String cardNumber) {
        if (cardNumber == null) {
            return false;
        }
        String digits = cardNumber.replace(" ", "");
        if (digits.length() != CARD_LENGTH || !digits.chars().allMatch(Character::isDigit)) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < digits.length(); i++) {
            int d = digits.charAt(digits.length() - 1 - i) - '0';
            if (i % 2 == 1) {
                d *= 2;
                if (d > 9) {
                    d -= 9;
                }
            }
            sum += d;
        }
        return sum % 10 == 0;
    }

    @Override
    public boolean pay(double amount) {
        if (!valid || amount <= 0) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }
}
