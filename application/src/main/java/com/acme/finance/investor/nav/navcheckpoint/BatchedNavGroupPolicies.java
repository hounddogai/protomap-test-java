package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.numbers.Numbers;

public final class BatchedNavGroupPolicies {
    private BatchedNavGroupPolicies() {}

    public static double batchedNavGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.25;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a batched nav group score falls in. */
    public static String classifyBatchedNavGroup(double score) {
        if (score < 32.9) {
            return "watch";
        }
        if (score < 53.4) {
            return "critical";
        }
        if (score < 80.0) {
            return "medium";
        }
        return "high";
    }

    public static String batchedNavGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
