package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FallbackPolicyBreachRecordPolicies {
    private FallbackPolicyBreachRecordPolicies() {}

    public static double fallbackPolicyBreachRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int fallbackPolicyBreachRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 90671.0, in order. */
    public static int fallbackPolicyBreachRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 90671.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
