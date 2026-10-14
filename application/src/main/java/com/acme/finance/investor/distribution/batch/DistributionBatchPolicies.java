package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.numbers.Numbers;

public final class DistributionBatchPolicies {
    private DistributionBatchPolicies() {}

    public static double distributionBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.19;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a distribution batch score falls in. */
    public static String classifyDistributionBatch(double score) {
        if (score < 34.3) {
            return "watch";
        }
        if (score < 69.2) {
            return "high";
        }
        return "ok";
    }

    public static String distributionBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
