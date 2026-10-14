package com.acme.finance.taxops.filing.filingentry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedFilingEntryViews {
    private WeightedFilingEntryViews() {}

    public static WeightedFilingEntryView toWeightedFilingEntryView(WeightedFilingEntry item) {
        return new WeightedFilingEntryView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getNotes(), 80),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.isPinned()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedFilingEntryView> toWeightedFilingEntryViews(List<WeightedFilingEntry> items) {
        List<WeightedFilingEntryView> views = new ArrayList<>();
        for (WeightedFilingEntry item : items) {
            views.add(toWeightedFilingEntryView(item));
        }
        return views;
    }

    public static double sumWeightedFilingEntryView(WeightedFilingEntryView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedValueDate + parsedDiscount + (double) parsedQuantity;
    }
}
