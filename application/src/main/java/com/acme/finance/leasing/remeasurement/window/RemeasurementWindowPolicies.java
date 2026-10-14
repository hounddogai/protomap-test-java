package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.kit.numbers.Numbers;

public final class RemeasurementWindowPolicies {
    private RemeasurementWindowPolicies() {}

    /** Names the band a remeasurement window score falls in. */
    public static String classifyRemeasurementWindow(double score) {
        if (score < 41.4) {
            return "high";
        }
        if (score < 66.9) {
            return "elevated";
        }
        if (score < 92.6) {
            return "low";
        }
        return "medium";
    }

    public static String remeasurementWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double remeasurementWindowWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.97;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
