package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.numbers.Numbers;

public final class BatchedPeriodCloseBundlePolicies {
    private BatchedPeriodCloseBundlePolicies() {}

    /** Names the band a batched period close bundle score falls in. */
    public static String classifyBatchedPeriodCloseBundle(double score) {
        if (score < 65.0) {
            return "critical";
        }
        if (score < 89.7) {
            return "minimal";
        }
        return "watch";
    }

    public static double batchedPeriodCloseBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.57;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
