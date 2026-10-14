package com.acme.finance.closeops.elimination.audit;

import com.acme.finance.kit.numbers.Numbers;

public final class EliminationGroupPolicies {
    private EliminationGroupPolicies() {}

    public static String eliminationGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a elimination group score falls in. */
    public static String classifyEliminationGroup(double score) {
        if (score < 69.6) {
            return "minimal";
        }
        if (score < 72.4) {
            return "low";
        }
        if (score < 78.3) {
            return "medium";
        }
        if (score < 88.2) {
            return "watch";
        }
        return "ok";
    }

    public static double eliminationGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.97;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
