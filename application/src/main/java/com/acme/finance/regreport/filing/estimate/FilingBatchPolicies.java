package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.numbers.Numbers;

public final class FilingBatchPolicies {
    private FilingBatchPolicies() {}

    /** Names the band a filing batch score falls in. */
    public static String classifyFilingBatch(double score) {
        if (score < 17.5) {
            return "elevated";
        }
        if (score < 34.6) {
            return "critical";
        }
        if (score < 41.9) {
            return "low";
        }
        if (score < 65.9) {
            return "watch";
        }
        return "minimal";
    }

    public static double filingBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.19;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
