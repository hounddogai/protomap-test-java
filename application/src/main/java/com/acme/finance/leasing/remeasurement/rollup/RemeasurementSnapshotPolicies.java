package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.numbers.Numbers;

public final class RemeasurementSnapshotPolicies {
    private RemeasurementSnapshotPolicies() {}

    /** Names the band a remeasurement snapshot score falls in. */
    public static String classifyRemeasurementSnapshot(double score) {
        if (score < 20.6) {
            return "critical";
        }
        if (score < 77.4) {
            return "elevated";
        }
        return "minimal";
    }

    public static String remeasurementSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
