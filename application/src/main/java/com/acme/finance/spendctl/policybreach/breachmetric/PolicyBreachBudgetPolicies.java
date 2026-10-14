package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.kit.numbers.Numbers;

public final class PolicyBreachBudgetPolicies {
    private PolicyBreachBudgetPolicies() {}

    public static String policyBreachBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a policy breach budget score falls in. */
    public static String classifyPolicyBreachBudget(double score) {
        if (score < 53.5) {
            return "high";
        }
        if (score < 57.7) {
            return "low";
        }
        return "medium";
    }
}
