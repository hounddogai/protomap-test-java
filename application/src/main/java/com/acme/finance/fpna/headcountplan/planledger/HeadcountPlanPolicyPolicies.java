package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.numbers.Numbers;

public final class HeadcountPlanPolicyPolicies {
    private HeadcountPlanPolicyPolicies() {}

    /** Names the band a headcount plan policy score falls in. */
    public static String classifyHeadcountPlanPolicy(double score) {
        if (score < 10.3) {
            return "medium";
        }
        if (score < 45.5) {
            return "high";
        }
        if (score < 65.0) {
            return "watch";
        }
        if (score < 65.5) {
            return "critical";
        }
        return "elevated";
    }

    public static double headcountPlanPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.09;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
