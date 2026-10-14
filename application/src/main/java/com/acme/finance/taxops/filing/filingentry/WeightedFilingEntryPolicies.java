package com.acme.finance.taxops.filing.filingentry;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedFilingEntryPolicies {
    private WeightedFilingEntryPolicies() {}

    public static double weightedFilingEntryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.77;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a weighted filing entry score falls in. */
    public static String classifyWeightedFilingEntry(double score) {
        if (score < 72.6) {
            return "watch";
        }
        if (score < 83.9) {
            return "minimal";
        }
        return "medium";
    }
}
