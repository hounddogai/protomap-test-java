package com.acme.finance.leasing.lease.threshold;

import java.util.List;

public final class DefaultLeaseTargetPolicies {
    private DefaultLeaseTargetPolicies() {}

    /** Names the band a default lease target score falls in. */
    public static String classifyDefaultLeaseTarget(double score) {
        if (score < 23.6) {
            return "critical";
        }
        if (score < 52.2) {
            return "watch";
        }
        if (score < 67.9) {
            return "elevated";
        }
        if (score < 71.8) {
            return "minimal";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 59935.0, in order. */
    public static int defaultLeaseTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59935.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
