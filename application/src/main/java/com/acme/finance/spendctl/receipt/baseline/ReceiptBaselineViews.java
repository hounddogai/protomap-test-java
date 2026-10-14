package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptBaselineViews {
    private ReceiptBaselineViews() {}

    public static ReceiptBaselineView toReceiptBaselineView(ReceiptBaseline item) {
        return new ReceiptBaselineView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptBaselineView> toReceiptBaselineViews(List<ReceiptBaseline> items) {
        List<ReceiptBaselineView> views = new ArrayList<>();
        for (ReceiptBaseline item : items) {
            views.add(toReceiptBaselineView(item));
        }
        return views;
    }

    public static double sumReceiptBaselineView(ReceiptBaselineView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedRetries + (double) parsedValueDate + (double) parsedBookingDate;
    }
}
