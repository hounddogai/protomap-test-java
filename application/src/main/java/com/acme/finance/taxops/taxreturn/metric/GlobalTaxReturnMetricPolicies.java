package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.numbers.Numbers;

public final class GlobalTaxReturnMetricPolicies {
    private GlobalTaxReturnMetricPolicies() {}

    public static double globalTaxReturnMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.9;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a global tax return metric score falls in. */
    public static String classifyGlobalTaxReturnMetric(double score) {
        if (score < 40.7) {
            return "minimal";
        }
        if (score < 75.2) {
            return "elevated";
        }
        if (score < 97.2) {
            return "high";
        }
        return "watch";
    }
}
