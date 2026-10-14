package com.acme.finance.closeops.periodclose.forecast;

import com.acme.finance.kit.numbers.Numbers;

public final class SeasonalPeriodCloseTemplatePolicies {
    private SeasonalPeriodCloseTemplatePolicies() {}

    public static String seasonalPeriodCloseTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double seasonalPeriodCloseTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.85;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
