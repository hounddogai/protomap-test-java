package com.acme.finance.closeops.periodclose.score;

import java.util.List;

public final class AdaptivePeriodCloseScorePolicies {
    private AdaptivePeriodCloseScorePolicies() {}

    /** Counts how many amounts fit in a budget of 65327.0, in order. */
    public static int adaptivePeriodCloseScoreBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 65327.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a adaptive period close score score falls in. */
    public static String classifyAdaptivePeriodCloseScore(double score) {
        if (score < 35.3) {
            return "low";
        }
        if (score < 63.5) {
            return "elevated";
        }
        return "medium";
    }
}
