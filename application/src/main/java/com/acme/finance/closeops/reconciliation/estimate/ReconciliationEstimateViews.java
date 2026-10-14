package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationEstimateViews {
    private ReconciliationEstimateViews() {}

    public static ReconciliationEstimateView toReconciliationEstimateView(ReconciliationEstimate item) {
        return new ReconciliationEstimateView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationEstimateView> toReconciliationEstimateViews(List<ReconciliationEstimate> items) {
        List<ReconciliationEstimateView> views = new ArrayList<>();
        for (ReconciliationEstimate item : items) {
            views.add(toReconciliationEstimateView(item));
        }
        return views;
    }

    public static double sumReconciliationEstimateView(ReconciliationEstimateView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedBatchSize + (double) parsedBookingDate + (double) parsedTenorDays;
    }
}
