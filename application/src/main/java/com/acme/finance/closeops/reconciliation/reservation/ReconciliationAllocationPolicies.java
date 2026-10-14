package com.acme.finance.closeops.reconciliation.reservation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ReconciliationAllocationPolicies {
    private ReconciliationAllocationPolicies() {}

    public static double reconciliationAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.31;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a reconciliation allocation score falls in. */
    public static String classifyReconciliationAllocation(double score) {
        if (score < 4.5) {
            return "minimal";
        }
        if (score < 15.5) {
            return "ok";
        }
        if (score < 28.5) {
            return "elevated";
        }
        if (score < 40.5) {
            return "low";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 99481.0, in order. */
    public static int reconciliationAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99481.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String reconciliationAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
