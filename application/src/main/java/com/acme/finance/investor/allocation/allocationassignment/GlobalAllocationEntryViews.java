package com.acme.finance.investor.allocation.allocationassignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalAllocationEntryViews {
    private GlobalAllocationEntryViews() {}

    public static GlobalAllocationEntryView toGlobalAllocationEntryView(GlobalAllocationEntry item) {
        return new GlobalAllocationEntryView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                Text.truncate(item.getSource(), 120),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getAttempts()),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getCountry(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalAllocationEntryView> toGlobalAllocationEntryViews(List<GlobalAllocationEntry> items) {
        List<GlobalAllocationEntryView> views = new ArrayList<>();
        for (GlobalAllocationEntry item : items) {
            views.add(toGlobalAllocationEntryView(item));
        }
        return views;
    }

    public static double sumGlobalAllocationEntryView(GlobalAllocationEntryView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedDiscount + (double) parsedAttempts + parsedAmount;
    }
}
