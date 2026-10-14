package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseRollupViews {
    private LeaseRollupViews() {}

    public static LeaseRollupView toLeaseRollupView(LeaseRollup item) {
        return new LeaseRollupView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseRollupView> toLeaseRollupViews(List<LeaseRollup> items) {
        List<LeaseRollupView> views = new ArrayList<>();
        for (LeaseRollup item : items) {
            views.add(toLeaseRollupView(item));
        }
        return views;
    }

    public static double sumLeaseRollupView(LeaseRollupView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedQuantity + parsedExposure + (double) parsedDurationMinutes;
    }
}
