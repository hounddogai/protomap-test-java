package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.List;

public final class PendingLiquidityVariancePolicies {
    private PendingLiquidityVariancePolicies() {}

    /** Counts how many amounts fit in a budget of 22770.0, in order. */
    public static int pendingLiquidityVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 22770.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a pending liquidity variance score falls in. */
    public static String classifyPendingLiquidityVariance(double score) {
        if (score < 55.9) {
            return "low";
        }
        if (score < 62.4) {
            return "minimal";
        }
        if (score < 92.4) {
            return "elevated";
        }
        return "high";
    }
}
