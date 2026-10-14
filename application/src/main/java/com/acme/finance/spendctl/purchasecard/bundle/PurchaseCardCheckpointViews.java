package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardCheckpointViews {
    private PurchaseCardCheckpointViews() {}

    public static PurchaseCardCheckpointView toPurchaseCardCheckpointView(PurchaseCardCheckpoint item) {
        return new PurchaseCardCheckpointView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getCreatedAt()),
                item.getReviewer(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardCheckpointView> toPurchaseCardCheckpointViews(List<PurchaseCardCheckpoint> items) {
        List<PurchaseCardCheckpointView> views = new ArrayList<>();
        for (PurchaseCardCheckpoint item : items) {
            views.add(toPurchaseCardCheckpointView(item));
        }
        return views;
    }

    public static double sumPurchaseCardCheckpointView(PurchaseCardCheckpointView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedInterestRate + (double) parsedAttempts + (double) parsedDurationMinutes;
    }
}
