package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPerformanceObligationExceptionViews {
    private BatchedPerformanceObligationExceptionViews() {}

    public static BatchedPerformanceObligationExceptionView toBatchedPerformanceObligationExceptionView(BatchedPerformanceObligationException item) {
        return new BatchedPerformanceObligationExceptionView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedPerformanceObligationExceptionView> toBatchedPerformanceObligationExceptionViews(List<BatchedPerformanceObligationException> items) {
        List<BatchedPerformanceObligationExceptionView> views = new ArrayList<>();
        for (BatchedPerformanceObligationException item : items) {
            views.add(toBatchedPerformanceObligationExceptionView(item));
        }
        return views;
    }

    public static double sumBatchedPerformanceObligationExceptionView(BatchedPerformanceObligationExceptionView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return (double) parsedVersion + parsedBudget + (double) parsedBookingDate;
    }
}
