package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationProfileViews {
    private PerformanceObligationProfileViews() {}

    public static PerformanceObligationProfileView toPerformanceObligationProfileView(PerformanceObligationProfile item) {
        return new PerformanceObligationProfileView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationProfileView> toPerformanceObligationProfileViews(List<PerformanceObligationProfile> items) {
        List<PerformanceObligationProfileView> views = new ArrayList<>();
        for (PerformanceObligationProfile item : items) {
            views.add(toPerformanceObligationProfileView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationProfileView(PerformanceObligationProfileView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedSequence + parsedMinimum + (double) parsedWindowDays;
    }
}
