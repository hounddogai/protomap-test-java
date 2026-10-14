package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PolicyBreachSummaryPolicies {
    private PolicyBreachSummaryPolicies() {}

    /** Counts how many amounts fit in a budget of 54765.0, in order. */
    public static int policyBreachSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54765.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double policyBreachSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.35;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int policyBreachSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
