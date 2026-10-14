package com.acme.finance.leasing.lease.rollup;

import java.util.List;

public final class LeaseTargetPolicies {
    private LeaseTargetPolicies() {}

    /** Counts how many amounts fit in a budget of 52349.0, in order. */
    public static int leaseTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 52349.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a lease target score falls in. */
    public static String classifyLeaseTarget(double score) {
        if (score < 28.3) {
            return "elevated";
        }
        if (score < 58.5) {
            return "watch";
        }
        return "low";
    }
}
