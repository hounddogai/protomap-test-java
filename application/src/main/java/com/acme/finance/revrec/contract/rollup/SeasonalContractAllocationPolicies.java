package com.acme.finance.revrec.contract.rollup;

import java.util.List;

public final class SeasonalContractAllocationPolicies {
    private SeasonalContractAllocationPolicies() {}

    /** Counts how many amounts fit in a budget of 73814.0, in order. */
    public static int seasonalContractAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 73814.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a seasonal contract allocation score falls in. */
    public static String classifySeasonalContractAllocation(double score) {
        if (score < 33.3) {
            return "critical";
        }
        if (score < 34.1) {
            return "minimal";
        }
        if (score < 51.4) {
            return "ok";
        }
        if (score < 92.8) {
            return "low";
        }
        return "elevated";
    }
}
