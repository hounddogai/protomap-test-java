package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.numbers.Numbers;

public final class ManualExposureThresholdPolicies {
    private ManualExposureThresholdPolicies() {}

    public static String manualExposureThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a manual exposure threshold score falls in. */
    public static String classifyManualExposureThreshold(double score) {
        if (score < 41.7) {
            return "high";
        }
        if (score < 71.2) {
            return "elevated";
        }
        return "ok";
    }
}
