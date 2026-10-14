package com.acme.finance.cashmgmt.cashposition.positionrule;

import com.acme.finance.kit.numbers.Numbers;

public final class BatchedCashPositionAdjustmentPolicies {
    private BatchedCashPositionAdjustmentPolicies() {}

    public static int batchedCashPositionAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static double batchedCashPositionAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.63;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a batched cash position adjustment score falls in. */
    public static String classifyBatchedCashPositionAdjustment(double score) {
        if (score < 14.9) {
            return "low";
        }
        if (score < 20.5) {
            return "minimal";
        }
        if (score < 50.6) {
            return "watch";
        }
        return "medium";
    }
}
