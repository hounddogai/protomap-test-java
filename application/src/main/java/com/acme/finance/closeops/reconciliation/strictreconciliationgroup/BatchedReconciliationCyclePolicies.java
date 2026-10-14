package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BatchedReconciliationCyclePolicies {
    private BatchedReconciliationCyclePolicies() {}

    /** Names the band a batched reconciliation cycle score falls in. */
    public static String classifyBatchedReconciliationCycle(double score) {
        if (score < 52.1) {
            return "high";
        }
        if (score < 77.9) {
            return "medium";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 93578.0, in order. */
    public static int batchedReconciliationCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 93578.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double batchedReconciliationCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.24;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
