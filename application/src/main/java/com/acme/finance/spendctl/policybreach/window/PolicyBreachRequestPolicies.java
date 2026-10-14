package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PolicyBreachRequestPolicies {
    private PolicyBreachRequestPolicies() {}

    public static int policyBreachRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static double policyBreachRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.37;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 31233.0, in order. */
    public static int policyBreachRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 31233.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
