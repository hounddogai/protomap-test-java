package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.numbers.Numbers;

public final class ProvisionSegmentPolicies {
    private ProvisionSegmentPolicies() {}

    public static String provisionSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a provision segment score falls in. */
    public static String classifyProvisionSegment(double score) {
        if (score < 48.4) {
            return "elevated";
        }
        if (score < 51.7) {
            return "minimal";
        }
        if (score < 61.5) {
            return "watch";
        }
        if (score < 81.9) {
            return "critical";
        }
        return "high";
    }
}
