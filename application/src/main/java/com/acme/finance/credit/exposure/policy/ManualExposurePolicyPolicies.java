package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.numbers.Numbers;

public final class ManualExposurePolicyPolicies {
    private ManualExposurePolicyPolicies() {}

    /** Names the band a manual exposure policy score falls in. */
    public static String classifyManualExposurePolicy(double score) {
        if (score < 37.9) {
            return "high";
        }
        if (score < 68.1) {
            return "medium";
        }
        if (score < 78.3) {
            return "elevated";
        }
        return "critical";
    }

    public static String manualExposurePolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
