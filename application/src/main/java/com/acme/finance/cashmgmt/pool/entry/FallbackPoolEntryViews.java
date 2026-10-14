package com.acme.finance.cashmgmt.pool.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackPoolEntryViews {
    private FallbackPoolEntryViews() {}

    public static FallbackPoolEntryView toFallbackPoolEntryView(FallbackPoolEntry item) {
        return new FallbackPoolEntryView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getSegment(), 120),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackPoolEntryView> toFallbackPoolEntryViews(List<FallbackPoolEntry> items) {
        List<FallbackPoolEntryView> views = new ArrayList<>();
        for (FallbackPoolEntry item : items) {
            views.add(toFallbackPoolEntryView(item));
        }
        return views;
    }

    public static double sumFallbackPoolEntryView(FallbackPoolEntryView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedThreshold + parsedInterestRate + parsedPrincipal;
    }
}
