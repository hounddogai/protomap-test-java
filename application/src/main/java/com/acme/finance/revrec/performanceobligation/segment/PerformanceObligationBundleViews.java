package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationBundleViews {
    private PerformanceObligationBundleViews() {}

    public static PerformanceObligationBundleView toPerformanceObligationBundleView(PerformanceObligationBundle item) {
        return new PerformanceObligationBundleView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getTimezone(),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationBundleView> toPerformanceObligationBundleViews(List<PerformanceObligationBundle> items) {
        List<PerformanceObligationBundleView> views = new ArrayList<>();
        for (PerformanceObligationBundle item : items) {
            views.add(toPerformanceObligationBundleView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationBundleView(PerformanceObligationBundleView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedGraceDays + parsedInterestRate;
    }
}
