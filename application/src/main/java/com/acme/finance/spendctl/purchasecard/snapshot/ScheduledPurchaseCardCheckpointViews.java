package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledPurchaseCardCheckpointViews {
    private ScheduledPurchaseCardCheckpointViews() {}

    public static ScheduledPurchaseCardCheckpointView toScheduledPurchaseCardCheckpointView(ScheduledPurchaseCardCheckpoint item) {
        return new ScheduledPurchaseCardCheckpointView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getCostCenter(), 40),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getSequence()),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledPurchaseCardCheckpointView> toScheduledPurchaseCardCheckpointViews(List<ScheduledPurchaseCardCheckpoint> items) {
        List<ScheduledPurchaseCardCheckpointView> views = new ArrayList<>();
        for (ScheduledPurchaseCardCheckpoint item : items) {
            views.add(toScheduledPurchaseCardCheckpointView(item));
        }
        return views;
    }

    public static double sumScheduledPurchaseCardCheckpointView(ScheduledPurchaseCardCheckpointView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return parsedCost + parsedInterestRate + (double) parsedBookingDate;
    }
}
