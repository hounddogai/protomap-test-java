package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPoolThresholdViews {
    private BatchedPoolThresholdViews() {}

    public static BatchedPoolThresholdView toBatchedPoolThresholdView(BatchedPoolThreshold item) {
        return new BatchedPoolThresholdView(
                item.getCode(),
                item.getName(),
                item.getOwnerId(),
                item.getEntityCode(),
                item.getLabel(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getQuantity()),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedPoolThresholdView> toBatchedPoolThresholdViews(List<BatchedPoolThreshold> items) {
        List<BatchedPoolThresholdView> views = new ArrayList<>();
        for (BatchedPoolThreshold item : items) {
            views.add(toBatchedPoolThresholdView(item));
        }
        return views;
    }

    public static double sumBatchedPoolThresholdView(BatchedPoolThresholdView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return parsedAmount + (double) parsedBookingDate + parsedCeiling;
    }
}
