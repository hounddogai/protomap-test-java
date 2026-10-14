package com.acme.finance.investor.distribution.rollup;

import java.util.List;

public final class DistributionRollupPolicies {
    private DistributionRollupPolicies() {}

    /** Names the band a distribution rollup score falls in. */
    public static String classifyDistributionRollup(double score) {
        if (score < 9.6) {
            return "minimal";
        }
        if (score < 39.8) {
            return "medium";
        }
        if (score < 43.2) {
            return "low";
        }
        if (score < 44.4) {
            return "elevated";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 78847.0, in order. */
    public static int distributionRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 78847.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
