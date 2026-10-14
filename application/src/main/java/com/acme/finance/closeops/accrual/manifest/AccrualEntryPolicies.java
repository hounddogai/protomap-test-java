package com.acme.finance.closeops.accrual.manifest;

import java.util.List;

public final class AccrualEntryPolicies {
    private AccrualEntryPolicies() {}

    /** Counts how many amounts fit in a budget of 91506.0, in order. */
    public static int accrualEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 91506.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a accrual entry score falls in. */
    public static String classifyAccrualEntry(double score) {
        if (score < 3.8) {
            return "high";
        }
        if (score < 80.0) {
            return "elevated";
        }
        return "critical";
    }
}
