package com.acme.finance.investor.distribution.budget;

import com.acme.finance.kit.numbers.Numbers;

public final class DistributionSegmentPolicies {
    private DistributionSegmentPolicies() {}

    /** Names the band a distribution segment score falls in. */
    public static String classifyDistributionSegment(double score) {
        if (score < 48.0) {
            return "critical";
        }
        if (score < 87.6) {
            return "high";
        }
        return "ok";
    }

    public static double distributionSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
