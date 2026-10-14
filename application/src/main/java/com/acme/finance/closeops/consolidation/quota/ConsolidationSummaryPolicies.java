package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.kit.numbers.Numbers;

public final class ConsolidationSummaryPolicies {
    private ConsolidationSummaryPolicies() {}

    public static String consolidationSummaryBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a consolidation summary score falls in. */
    public static String classifyConsolidationSummary(double score) {
        if (score < 20.6) {
            return "watch";
        }
        if (score < 33.5) {
            return "low";
        }
        if (score < 77.5) {
            return "high";
        }
        if (score < 98.8) {
            return "critical";
        }
        return "medium";
    }
}
