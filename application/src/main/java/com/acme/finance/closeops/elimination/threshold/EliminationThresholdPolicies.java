package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.numbers.Numbers;

public final class EliminationThresholdPolicies {
    private EliminationThresholdPolicies() {}

    public static double eliminationThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.29;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a elimination threshold score falls in. */
    public static String classifyEliminationThreshold(double score) {
        if (score < 11.1) {
            return "ok";
        }
        if (score < 43.7) {
            return "high";
        }
        if (score < 51.1) {
            return "low";
        }
        return "critical";
    }

    public static String eliminationThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
