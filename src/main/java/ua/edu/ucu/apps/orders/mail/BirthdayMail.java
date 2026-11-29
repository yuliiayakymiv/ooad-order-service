package ua.edu.ucu.apps.orders.mail;

/** A birthday letter. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client) + "\n\n"
                + "Happy birthday from the whole flower shop! "
                + "Come by this week for a bouquet with a 20% discount.\n\n"
                + "Best wishes,\nFlower Store";
        return new Mail(client.getEmail(), "Happy birthday, " + client.getName() + "!", body);
    }
}
