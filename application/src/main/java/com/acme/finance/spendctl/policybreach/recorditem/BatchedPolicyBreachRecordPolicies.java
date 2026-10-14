package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public final class BatchedPolicyBreachRecordPolicies {
    private BatchedPolicyBreachRecordPolicies() {}

    /** Names the band a batched policy breach record score falls in. */
    public static String classifyBatchedPolicyBreachRecord(double score) {
        if (score < 33.2) {
            return "low";
        }
        if (score < 36.6) {
            return "high";
        }
        if (score < 67.8) {
            return "watch";
        }
        return "elevated";
    }

    public static double batchedPolicyBreachRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.77;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
