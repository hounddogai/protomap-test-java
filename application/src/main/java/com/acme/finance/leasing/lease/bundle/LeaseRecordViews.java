package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseRecordViews {
    private LeaseRecordViews() {}

    public static LeaseRecordView toLeaseRecordView(LeaseRecord item) {
        return new LeaseRecordView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseRecordView> toLeaseRecordViews(List<LeaseRecord> items) {
        List<LeaseRecordView> views = new ArrayList<>();
        for (LeaseRecord item : items) {
            views.add(toLeaseRecordView(item));
        }
        return views;
    }

    public static double sumLeaseRecordView(LeaseRecordView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedMinimum + (double) parsedQuantity + (double) parsedStartsAt;
    }
}
