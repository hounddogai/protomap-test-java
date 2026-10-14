package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedEliminationAuditPolicies {
    private WeightedEliminationAuditPolicies() {}

    public static String weightedEliminationAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int weightedEliminationAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a weighted elimination audit score falls in. */
    public static String classifyWeightedEliminationAudit(double score) {
        if (score < 7.1) {
            return "medium";
        }
        if (score < 66.0) {
            return "ok";
        }
        if (score < 67.0) {
            return "watch";
        }
        if (score < 98.9) {
            return "minimal";
        }
        return "low";
    }

    public static double weightedEliminationAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.01;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
