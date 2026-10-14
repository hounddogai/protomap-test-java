package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ScheduledReconciliationGroupPolicies {
    private ScheduledReconciliationGroupPolicies() {}

    public static int scheduledReconciliationGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    public static double scheduledReconciliationGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.68;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 87696.0, in order. */
    public static int scheduledReconciliationGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 87696.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
