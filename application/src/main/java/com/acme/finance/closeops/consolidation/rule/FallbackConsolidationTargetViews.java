package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackConsolidationTargetViews {
    private FallbackConsolidationTargetViews() {}

    public static FallbackConsolidationTargetView toFallbackConsolidationTargetView(FallbackConsolidationTarget item) {
        return new FallbackConsolidationTargetView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.isPinned()),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackConsolidationTargetView> toFallbackConsolidationTargetViews(List<FallbackConsolidationTarget> items) {
        List<FallbackConsolidationTargetView> views = new ArrayList<>();
        for (FallbackConsolidationTarget item : items) {
            views.add(toFallbackConsolidationTargetView(item));
        }
        return views;
    }

    public static double sumFallbackConsolidationTargetView(FallbackConsolidationTargetView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedRetries + (double) parsedAttempts + parsedThreshold;
    }
}
