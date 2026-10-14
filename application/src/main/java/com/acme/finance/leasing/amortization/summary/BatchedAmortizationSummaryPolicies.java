package com.acme.finance.leasing.amortization.summary;

import java.util.List;

public final class BatchedAmortizationSummaryPolicies {
    private BatchedAmortizationSummaryPolicies() {}

    /** Counts how many amounts fit in a budget of 99850.0, in order. */
    public static int batchedAmortizationSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99850.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a batched amortization summary score falls in. */
    public static String classifyBatchedAmortizationSummary(double score) {
        if (score < 23.0) {
            return "low";
        }
        if (score < 62.7) {
            return "medium";
        }
        if (score < 65.7) {
            return "high";
        }
        return "elevated";
    }
}
