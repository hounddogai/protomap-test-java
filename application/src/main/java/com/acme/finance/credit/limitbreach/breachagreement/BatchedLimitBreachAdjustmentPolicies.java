package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.numbers.Numbers;

public final class BatchedLimitBreachAdjustmentPolicies {
    private BatchedLimitBreachAdjustmentPolicies() {}

    public static int batchedLimitBreachAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a batched limit breach adjustment score falls in. */
    public static String classifyBatchedLimitBreachAdjustment(double score) {
        if (score < 4.5) {
            return "low";
        }
        if (score < 80.1) {
            return "medium";
        }
        return "high";
    }

    public static double batchedLimitBreachAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.42;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
