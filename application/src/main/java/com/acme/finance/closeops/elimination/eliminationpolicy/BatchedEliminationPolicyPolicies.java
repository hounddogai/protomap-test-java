package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BatchedEliminationPolicyPolicies {
    private BatchedEliminationPolicyPolicies() {}

    /** Names the band a batched elimination policy score falls in. */
    public static String classifyBatchedEliminationPolicy(double score) {
        if (score < 64.9) {
            return "high";
        }
        if (score < 84.1) {
            return "elevated";
        }
        return "ok";
    }

    public static String batchedEliminationPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 21660.0, in order. */
    public static int batchedEliminationPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 21660.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
