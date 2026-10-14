package com.acme.finance.revrec.performanceobligation.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationMetricViews {
    private PerformanceObligationMetricViews() {}

    public static PerformanceObligationMetricView toPerformanceObligationMetricView(PerformanceObligationMetric item) {
        return new PerformanceObligationMetricView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationMetricView> toPerformanceObligationMetricViews(List<PerformanceObligationMetric> items) {
        List<PerformanceObligationMetricView> views = new ArrayList<>();
        for (PerformanceObligationMetric item : items) {
            views.add(toPerformanceObligationMetricView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationMetricView(PerformanceObligationMetricView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedBudget + (double) parsedWindowDays + parsedExposure;
    }
}
