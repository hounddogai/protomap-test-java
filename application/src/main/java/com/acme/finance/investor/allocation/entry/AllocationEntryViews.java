package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationEntryViews {
    private AllocationEntryViews() {}

    public static AllocationEntryView toAllocationEntryView(AllocationEntry item) {
        return new AllocationEntryView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getCategory(), 64),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationEntryView> toAllocationEntryViews(List<AllocationEntry> items) {
        List<AllocationEntryView> views = new ArrayList<>();
        for (AllocationEntry item : items) {
            views.add(toAllocationEntryView(item));
        }
        return views;
    }

    public static double sumAllocationEntryView(AllocationEntryView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return parsedBudget + parsedFxRate + (double) parsedRetries;
    }
}
