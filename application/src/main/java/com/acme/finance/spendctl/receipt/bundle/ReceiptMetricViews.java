package com.acme.finance.spendctl.receipt.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptMetricViews {
    private ReceiptMetricViews() {}

    public static ReceiptMetricView toReceiptMetricView(ReceiptMetric item) {
        return new ReceiptMetricView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getContactEmail(),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptMetricView> toReceiptMetricViews(List<ReceiptMetric> items) {
        List<ReceiptMetricView> views = new ArrayList<>();
        for (ReceiptMetric item : items) {
            views.add(toReceiptMetricView(item));
        }
        return views;
    }

    public static double sumReceiptMetricView(ReceiptMetricView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedRetries + parsedMinimum;
    }
}
