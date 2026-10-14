package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationOverrideViews {
    private PerformanceObligationOverrideViews() {}

    public static PerformanceObligationOverrideView toPerformanceObligationOverrideView(PerformanceObligationOverride item) {
        return new PerformanceObligationOverrideView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getGlAccount(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Text.truncate(item.getTitle(), 40),
                String.valueOf(item.isArchived()),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationOverrideView> toPerformanceObligationOverrideViews(List<PerformanceObligationOverride> items) {
        List<PerformanceObligationOverrideView> views = new ArrayList<>();
        for (PerformanceObligationOverride item : items) {
            views.add(toPerformanceObligationOverrideView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationOverrideView(PerformanceObligationOverrideView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedCost = Double.parseDouble(view.costText());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        return parsedMargin + parsedCost + parsedMaximum;
    }
}
