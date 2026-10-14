package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.numbers.Numbers;

public final class DistributionBudgetPolicies {
    private DistributionBudgetPolicies() {}

    /** Names the band a distribution budget score falls in. */
    public static String classifyDistributionBudget(double score) {
        if (score < 55.9) {
            return "minimal";
        }
        if (score < 93.6) {
            return "ok";
        }
        if (score < 94.6) {
            return "watch";
        }
        if (score < 98.7) {
            return "elevated";
        }
        return "high";
    }

    public static double distributionBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.51;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
