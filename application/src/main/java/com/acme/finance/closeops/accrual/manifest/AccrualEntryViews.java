package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualEntryViews {
    private AccrualEntryViews() {}

    public static AccrualEntryView toAccrualEntryView(AccrualEntry item) {
        return new AccrualEntryView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getUpdatedAt()),
                item.getLabel(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getWindowDays()),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualEntryView> toAccrualEntryViews(List<AccrualEntry> items) {
        List<AccrualEntryView> views = new ArrayList<>();
        for (AccrualEntry item : items) {
            views.add(toAccrualEntryView(item));
        }
        return views;
    }

    public static double sumAccrualEntryView(AccrualEntryView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedCost = Double.parseDouble(view.cost());
        return parsedRatio + (double) parsedBatchSize + parsedCost;
    }
}
