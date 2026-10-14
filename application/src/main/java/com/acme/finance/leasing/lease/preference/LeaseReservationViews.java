package com.acme.finance.leasing.lease.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseReservationViews {
    private LeaseReservationViews() {}

    public static LeaseReservationView toLeaseReservationView(LeaseReservation item) {
        return new LeaseReservationView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseReservationView> toLeaseReservationViews(List<LeaseReservation> items) {
        List<LeaseReservationView> views = new ArrayList<>();
        for (LeaseReservation item : items) {
            views.add(toLeaseReservationView(item));
        }
        return views;
    }

    public static double sumLeaseReservationView(LeaseReservationView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedDiscount + parsedAmount + (double) parsedEndsAt;
    }
}
