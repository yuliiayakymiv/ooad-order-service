package ua.edu.ucu.apps.orders.order;

import java.io.PrintStream;

/** Our own observer: writes a log line on every status change. Added without changing {@link Order}. */
public class LoggingOrderObserver implements OrderObserver {
    private final PrintStream out;

    public LoggingOrderObserver() {
        this(System.out);
    }

    public LoggingOrderObserver(PrintStream out) {
        this.out = out;
    }

    @Override
    public void update(Order order, OrderStatus status) {
        out.printf("[order-log] Order #%d -> %s (total %.2f)%n", order.getId(), status, order.calculateTotalPrice());
    }
}
