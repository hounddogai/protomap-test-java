package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.numbers.Numbers;

public final class NexusReviewPolicies {
    private NexusReviewPolicies() {}

    public static String nexusReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a nexus review score falls in. */
    public static String classifyNexusReview(double score) {
        if (score < 9.9) {
            return "ok";
        }
        if (score < 12.6) {
            return "medium";
        }
        if (score < 58.6) {
            return "elevated";
        }
        return "high";
    }
}
