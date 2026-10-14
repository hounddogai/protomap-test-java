package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.numbers.Numbers;

public final class AllocationRulePolicies {
    private AllocationRulePolicies() {}

    /** Names the band a allocation rule score falls in. */
    public static String classifyAllocationRule(double score) {
        if (score < 29.3) {
            return "ok";
        }
        if (score < 50.5) {
            return "low";
        }
        if (score < 94.1) {
            return "elevated";
        }
        if (score < 96.3) {
            return "high";
        }
        return "medium";
    }

    public static double allocationRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.87;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
