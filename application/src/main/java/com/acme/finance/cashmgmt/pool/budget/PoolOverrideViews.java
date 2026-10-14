package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolOverrideViews {
    private PoolOverrideViews() {}

    public static PoolOverrideView toPoolOverrideView(PoolOverride item) {
        return new PoolOverrideView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.isArchived()),
                item.getFiscalPeriod(),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolOverrideView> toPoolOverrideViews(List<PoolOverride> items) {
        List<PoolOverrideView> views = new ArrayList<>();
        for (PoolOverride item : items) {
            views.add(toPoolOverrideView(item));
        }
        return views;
    }

    public static double sumPoolOverrideView(PoolOverrideView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedDurationMinutes + (double) parsedBookingDate + (double) parsedCapacity;
    }
}
