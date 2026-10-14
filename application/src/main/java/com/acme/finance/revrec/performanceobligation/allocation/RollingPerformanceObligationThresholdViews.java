package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingPerformanceObligationThresholdViews {
    private RollingPerformanceObligationThresholdViews() {}

    public static RollingPerformanceObligationThresholdView toRollingPerformanceObligationThresholdView(RollingPerformanceObligationThreshold item) {
        return new RollingPerformanceObligationThresholdView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getPhone(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingPerformanceObligationThresholdView> toRollingPerformanceObligationThresholdViews(List<RollingPerformanceObligationThreshold> items) {
        List<RollingPerformanceObligationThresholdView> views = new ArrayList<>();
        for (RollingPerformanceObligationThreshold item : items) {
            views.add(toRollingPerformanceObligationThresholdView(item));
        }
        return views;
    }

    public static double sumRollingPerformanceObligationThresholdView(RollingPerformanceObligationThresholdView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedInterestRate + (double) parsedSequence + parsedDiscount;
    }
}
