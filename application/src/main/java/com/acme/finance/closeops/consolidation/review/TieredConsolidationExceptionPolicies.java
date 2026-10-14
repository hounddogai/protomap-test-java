package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class TieredConsolidationExceptionPolicies {
    private TieredConsolidationExceptionPolicies() {}

    public static double tieredConsolidationExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.49;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 95091.0, in order. */
    public static int tieredConsolidationExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 95091.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
