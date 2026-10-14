package com.acme.finance.revrec.performanceobligation.entry;

import com.acme.finance.kit.numbers.Numbers;

public final class PerformanceObligationGroupPolicies {
    private PerformanceObligationGroupPolicies() {}

    public static double performanceObligationGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a performance obligation group score falls in. */
    public static String classifyPerformanceObligationGroup(double score) {
        if (score < 56.3) {
            return "minimal";
        }
        if (score < 72.0) {
            return "elevated";
        }
        if (score < 94.0) {
            return "medium";
        }
        return "low";
    }
}
