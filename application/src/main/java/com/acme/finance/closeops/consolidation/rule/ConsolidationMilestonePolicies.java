package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.numbers.Numbers;

public final class ConsolidationMilestonePolicies {
    private ConsolidationMilestonePolicies() {}

    public static double consolidationMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.33;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a consolidation milestone score falls in. */
    public static String classifyConsolidationMilestone(double score) {
        if (score < 10.8) {
            return "elevated";
        }
        if (score < 26.8) {
            return "low";
        }
        if (score < 34.7) {
            return "critical";
        }
        if (score < 59.4) {
            return "watch";
        }
        return "high";
    }
}
