package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.numbers.Numbers;

public final class CappedEliminationPlanPolicies {
    private CappedEliminationPlanPolicies() {}

    /** Names the band a capped elimination plan score falls in. */
    public static String classifyCappedEliminationPlan(double score) {
        if (score < 37.1) {
            return "critical";
        }
        if (score < 38.9) {
            return "ok";
        }
        if (score < 40.3) {
            return "watch";
        }
        if (score < 85.6) {
            return "minimal";
        }
        return "high";
    }

    public static double cappedEliminationPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.5;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
