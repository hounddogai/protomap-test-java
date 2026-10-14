package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public final class AccrualSummaryPolicies {
    private AccrualSummaryPolicies() {}

    public static double accrualSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.33;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a accrual summary score falls in. */
    public static String classifyAccrualSummary(double score) {
        if (score < 49.8) {
            return "medium";
        }
        if (score < 87.6) {
            return "watch";
        }
        return "low";
    }
}
