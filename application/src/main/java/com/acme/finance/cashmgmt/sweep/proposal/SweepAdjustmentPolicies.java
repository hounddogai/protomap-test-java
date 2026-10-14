package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.numbers.Numbers;

public final class SweepAdjustmentPolicies {
    private SweepAdjustmentPolicies() {}

    public static double sweepAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a sweep adjustment score falls in. */
    public static String classifySweepAdjustment(double score) {
        if (score < 70.8) {
            return "minimal";
        }
        if (score < 98.0) {
            return "low";
        }
        return "medium";
    }

    public static String sweepAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
