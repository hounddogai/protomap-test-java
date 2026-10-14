package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.numbers.Numbers;

public final class CovenantTierPolicies {
    private CovenantTierPolicies() {}

    public static double covenantTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.54;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a covenant tier score falls in. */
    public static String classifyCovenantTier(double score) {
        if (score < 8.1) {
            return "watch";
        }
        if (score < 38.1) {
            return "critical";
        }
        return "minimal";
    }
}
