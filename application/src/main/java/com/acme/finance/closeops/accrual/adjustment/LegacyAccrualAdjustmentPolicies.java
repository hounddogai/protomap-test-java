package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public final class LegacyAccrualAdjustmentPolicies {
    private LegacyAccrualAdjustmentPolicies() {}

    /** Names the band a legacy accrual adjustment score falls in. */
    public static String classifyLegacyAccrualAdjustment(double score) {
        if (score < 16.1) {
            return "high";
        }
        if (score < 44.9) {
            return "critical";
        }
        if (score < 45.6) {
            return "watch";
        }
        if (score < 61.8) {
            return "minimal";
        }
        return "low";
    }

    public static double legacyAccrualAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.38;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int legacyAccrualAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
