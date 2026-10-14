package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.numbers.Numbers;

public final class FallbackAllocationDraftPolicies {
    private FallbackAllocationDraftPolicies() {}

    /** Names the band a fallback allocation draft score falls in. */
    public static String classifyFallbackAllocationDraft(double score) {
        if (score < 32.4) {
            return "medium";
        }
        if (score < 57.4) {
            return "elevated";
        }
        if (score < 65.9) {
            return "ok";
        }
        return "high";
    }

    public static String fallbackAllocationDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
