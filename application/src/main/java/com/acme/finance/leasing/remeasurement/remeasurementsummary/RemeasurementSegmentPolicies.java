package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.numbers.Numbers;

public final class RemeasurementSegmentPolicies {
    private RemeasurementSegmentPolicies() {}

    public static double remeasurementSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.31;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a remeasurement segment score falls in. */
    public static String classifyRemeasurementSegment(double score) {
        if (score < 33.5) {
            return "low";
        }
        if (score < 68.3) {
            return "elevated";
        }
        return "critical";
    }

    public static String remeasurementSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
