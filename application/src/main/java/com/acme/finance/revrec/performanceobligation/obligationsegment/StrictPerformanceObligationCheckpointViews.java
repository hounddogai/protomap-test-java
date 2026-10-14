package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictPerformanceObligationCheckpointViews {
    private StrictPerformanceObligationCheckpointViews() {}

    public static StrictPerformanceObligationCheckpointView toStrictPerformanceObligationCheckpointView(StrictPerformanceObligationCheckpoint item) {
        return new StrictPerformanceObligationCheckpointView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getTimezone(), 80),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictPerformanceObligationCheckpointView> toStrictPerformanceObligationCheckpointViews(List<StrictPerformanceObligationCheckpoint> items) {
        List<StrictPerformanceObligationCheckpointView> views = new ArrayList<>();
        for (StrictPerformanceObligationCheckpoint item : items) {
            views.add(toStrictPerformanceObligationCheckpointView(item));
        }
        return views;
    }

    public static double sumStrictPerformanceObligationCheckpointView(StrictPerformanceObligationCheckpointView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedCost = Double.parseDouble(view.costText());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return parsedBudget + parsedCost + parsedTaxRate;
    }
}
