package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPeriodCloseClaimViews {
    private BatchedPeriodCloseClaimViews() {}

    public static BatchedPeriodCloseClaimView toBatchedPeriodCloseClaimView(BatchedPeriodCloseClaim item) {
        return new BatchedPeriodCloseClaimView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getChecksum(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedPeriodCloseClaimView> toBatchedPeriodCloseClaimViews(List<BatchedPeriodCloseClaim> items) {
        List<BatchedPeriodCloseClaimView> views = new ArrayList<>();
        for (BatchedPeriodCloseClaim item : items) {
            views.add(toBatchedPeriodCloseClaimView(item));
        }
        return views;
    }

    public static double sumBatchedPeriodCloseClaimView(BatchedPeriodCloseClaimView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedDiscount = Double.parseDouble(view.discountText());
        double parsedScore = Double.parseDouble(view.score());
        return parsedMaximum + parsedDiscount + parsedScore;
    }
}
