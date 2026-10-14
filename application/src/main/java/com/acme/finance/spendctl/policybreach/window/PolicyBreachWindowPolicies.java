package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PolicyBreachWindowPolicies {
    private PolicyBreachWindowPolicies() {}

    public static int policyBreachWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 98692.0, in order. */
    public static int policyBreachWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 98692.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double policyBreachWindowWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.08;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
