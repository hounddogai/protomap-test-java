package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.numbers.Numbers;

public final class TieredFilingEntryPolicies {
    private TieredFilingEntryPolicies() {}

    public static double tieredFilingEntryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.07;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int tieredFilingEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a tiered filing entry score falls in. */
    public static String classifyTieredFilingEntry(double score) {
        if (score < 87.7) {
            return "ok";
        }
        if (score < 93.9) {
            return "low";
        }
        return "minimal";
    }
}
