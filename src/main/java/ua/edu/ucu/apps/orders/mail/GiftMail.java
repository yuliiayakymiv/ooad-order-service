package ua.edu.ucu.apps.orders.mail;

/** A gift letter: chocolates for clients under 18, wine otherwise. */
public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < ADULT_AGE ? "a box of chocolates" : "a bottle of wine";
        String body = MailTemplate.greeting(client) + "\n\n"
                + "Thank you for shopping with us! With your next order you get " + gift + " as a gift.\n\n"
                + "Best wishes,\nFlower Store";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}
