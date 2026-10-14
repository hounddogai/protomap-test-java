package com.acme.finance.leasing.remeasurement.agreement;

import com.acme.finance.kit.numbers.Numbers;

public final class RemeasurementBaselinePolicies {
    private RemeasurementBaselinePolicies() {}

    /** Names the band a remeasurement baseline score falls in. */
    public static String classifyRemeasurementBaseline(double score) {
        if (score < 31.4) {
            return "critical";
        }
        if (score < 57.3) {
            return "watch";
        }
        if (score < 79.5) {
            return "low";
        }
        if (score < 92.7) {
            return "elevated";
        }
        return "minimal";
    }

    public static double remeasurementBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.97;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
