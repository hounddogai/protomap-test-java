package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedSweepVariancePolicies {
    private WeightedSweepVariancePolicies() {}

    public static double weightedSweepVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.29;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a weighted sweep variance score falls in. */
    public static String classifyWeightedSweepVariance(double score) {
        if (score < 10.9) {
            return "minimal";
        }
        if (score < 41.3) {
            return "medium";
        }
        return "elevated";
    }

    public static int weightedSweepVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
