package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationBundleViews {
    private ConsolidationBundleViews() {}

    public static ConsolidationBundleView toConsolidationBundleView(ConsolidationBundle item) {
        return new ConsolidationBundleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getSegment(), 40),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationBundleView> toConsolidationBundleViews(List<ConsolidationBundle> items) {
        List<ConsolidationBundleView> views = new ArrayList<>();
        for (ConsolidationBundle item : items) {
            views.add(toConsolidationBundleView(item));
        }
        return views;
    }

    public static double sumConsolidationBundleView(ConsolidationBundleView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedUpdatedAt + (double) parsedRetries + (double) parsedTenorDays;
    }
}
