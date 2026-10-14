package com.acme.finance.spendctl.receipt.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptEntryViews {
    private ReceiptEntryViews() {}

    public static ReceiptEntryView toReceiptEntryView(ReceiptEntry item) {
        return new ReceiptEntryView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getCreatedAt()),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptEntryView> toReceiptEntryViews(List<ReceiptEntry> items) {
        List<ReceiptEntryView> views = new ArrayList<>();
        for (ReceiptEntry item : items) {
            views.add(toReceiptEntryView(item));
        }
        return views;
    }

    public static double sumReceiptEntryView(ReceiptEntryView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedBatchSize + parsedRate + (double) parsedCreatedAt;
    }
}
