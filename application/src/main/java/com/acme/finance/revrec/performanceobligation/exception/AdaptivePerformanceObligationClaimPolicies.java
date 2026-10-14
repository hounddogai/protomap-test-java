package com.acme.finance.revrec.performanceobligation.exception;

import java.util.List;

public final class AdaptivePerformanceObligationClaimPolicies {
    private AdaptivePerformanceObligationClaimPolicies() {}

    /** Names the band a adaptive performance obligation claim score falls in. */
    public static String classifyAdaptivePerformanceObligationClaim(double score) {
        if (score < 68.0) {
            return "elevated";
        }
        if (score < 79.6) {
            return "minimal";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 52886.0, in order. */
    public static int adaptivePerformanceObligationClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 52886.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
