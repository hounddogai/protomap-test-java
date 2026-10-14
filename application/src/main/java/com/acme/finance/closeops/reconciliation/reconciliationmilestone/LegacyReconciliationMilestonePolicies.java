package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LegacyReconciliationMilestonePolicies {
    private LegacyReconciliationMilestonePolicies() {}

    /** Counts how many amounts fit in a budget of 14679.0, in order. */
    public static int legacyReconciliationMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 14679.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double legacyReconciliationMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.9;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
