package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.numbers.Numbers;

public final class GlobalWithholdingCheckpointPolicies {
    private GlobalWithholdingCheckpointPolicies() {}

    public static double globalWithholdingCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.37;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a global withholding checkpoint score falls in. */
    public static String classifyGlobalWithholdingCheckpoint(double score) {
        if (score < 27.4) {
            return "watch";
        }
        if (score < 73.7) {
            return "minimal";
        }
        return "low";
    }

    public static String globalWithholdingCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
