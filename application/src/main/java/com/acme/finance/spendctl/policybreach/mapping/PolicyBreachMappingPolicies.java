package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.numbers.Numbers;

public final class PolicyBreachMappingPolicies {
    private PolicyBreachMappingPolicies() {}

    /** Names the band a policy breach mapping score falls in. */
    public static String classifyPolicyBreachMapping(double score) {
        if (score < 20.5) {
            return "elevated";
        }
        if (score < 22.2) {
            return "low";
        }
        if (score < 31.0) {
            return "medium";
        }
        return "minimal";
    }

    public static double policyBreachMappingWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.83;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
