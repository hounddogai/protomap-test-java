package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PolicyBreachAssignmentPolicies {
    private PolicyBreachAssignmentPolicies() {}

    public static double policyBreachAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.7;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 99504.0, in order. */
    public static int policyBreachAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99504.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a policy breach assignment score falls in. */
    public static String classifyPolicyBreachAssignment(double score) {
        if (score < 50.2) {
            return "critical";
        }
        if (score < 54.5) {
            return "watch";
        }
        if (score < 66.2) {
            return "minimal";
        }
        if (score < 66.6) {
            return "low";
        }
        return "elevated";
    }
}
