package com.acme.finance.closeops.accrual.policy;

import java.util.List;

public final class AccrualMappingPolicies {
    private AccrualMappingPolicies() {}

    /** Names the band a accrual mapping score falls in. */
    public static String classifyAccrualMapping(double score) {
        if (score < 30.6) {
            return "medium";
        }
        if (score < 51.1) {
            return "elevated";
        }
        if (score < 60.4) {
            return "low";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 60790.0, in order. */
    public static int accrualMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60790.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
