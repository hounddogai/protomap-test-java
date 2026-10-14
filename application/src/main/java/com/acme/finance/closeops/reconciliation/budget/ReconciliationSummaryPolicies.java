package com.acme.finance.closeops.reconciliation.budget;

import java.util.List;

public final class ReconciliationSummaryPolicies {
    private ReconciliationSummaryPolicies() {}

    /** Counts how many amounts fit in a budget of 71647.0, in order. */
    public static int reconciliationSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 71647.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a reconciliation summary score falls in. */
    public static String classifyReconciliationSummary(double score) {
        if (score < 80.1) {
            return "ok";
        }
        if (score < 93.1) {
            return "medium";
        }
        return "minimal";
    }
}
