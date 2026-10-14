package com.acme.finance.revrec.performanceobligation.obligationentry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackPerformanceObligationEntryViews {
    private FallbackPerformanceObligationEntryViews() {}

    public static FallbackPerformanceObligationEntryView toFallbackPerformanceObligationEntryView(FallbackPerformanceObligationEntry item) {
        return new FallbackPerformanceObligationEntryView(
                item.getCode(),
                item.getLabel(),
                item.getPhone(),
                item.getRegion(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackPerformanceObligationEntryView> toFallbackPerformanceObligationEntryViews(List<FallbackPerformanceObligationEntry> items) {
        List<FallbackPerformanceObligationEntryView> views = new ArrayList<>();
        for (FallbackPerformanceObligationEntry item : items) {
            views.add(toFallbackPerformanceObligationEntryView(item));
        }
        return views;
    }

    public static double sumFallbackPerformanceObligationEntryView(FallbackPerformanceObligationEntryView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedAttempts + parsedMargin + parsedExposure;
    }
}
