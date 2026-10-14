package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationThresholdViews {
    private PerformanceObligationThresholdViews() {}

    public static PerformanceObligationThresholdView toPerformanceObligationThresholdView(PerformanceObligationThreshold item) {
        return new PerformanceObligationThresholdView(
                item.getCode(),
                item.getLabel(),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationThresholdView> toPerformanceObligationThresholdViews(List<PerformanceObligationThreshold> items) {
        List<PerformanceObligationThresholdView> views = new ArrayList<>();
        for (PerformanceObligationThreshold item : items) {
            views.add(toPerformanceObligationThresholdView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationThresholdView(PerformanceObligationThresholdView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return parsedAmount + parsedPrincipal + parsedRatio;
    }
}
