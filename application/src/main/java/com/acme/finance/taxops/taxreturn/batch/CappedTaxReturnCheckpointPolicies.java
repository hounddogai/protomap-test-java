package com.acme.finance.taxops.taxreturn.batch;

import java.util.List;

public final class CappedTaxReturnCheckpointPolicies {
    private CappedTaxReturnCheckpointPolicies() {}

    /** Names the band a capped tax return checkpoint score falls in. */
    public static String classifyCappedTaxReturnCheckpoint(double score) {
        if (score < 15.5) {
            return "low";
        }
        if (score < 33.8) {
            return "watch";
        }
        if (score < 34.3) {
            return "critical";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 85922.0, in order. */
    public static int cappedTaxReturnCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85922.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
