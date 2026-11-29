package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivers with DHL; returns a tracking note that starts with "DHL". */
public class DhlDeliveryStrategy implements Delivery {
    private static final AtomicLong TRACKING = new AtomicLong(1);

    @Override
    public String deliver(List<Item> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Nothing to deliver");
        }
        return String.format("DHL: %d item(s), tracking #DHL-%06d", items.size(), TRACKING.getAndIncrement());
    }
}
