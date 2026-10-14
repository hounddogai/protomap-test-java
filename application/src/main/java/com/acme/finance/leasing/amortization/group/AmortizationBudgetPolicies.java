package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AmortizationBudgetPolicies {
    private AmortizationBudgetPolicies() {}

    public static int amortizationBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static double amortizationBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 44281.0, in order. */
    public static int amortizationBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 44281.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
