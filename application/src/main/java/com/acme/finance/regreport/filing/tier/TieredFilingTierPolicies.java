package com.acme.finance.regreport.filing.tier;

import java.util.List;

public final class TieredFilingTierPolicies {
    private TieredFilingTierPolicies() {}

    /** Names the band a tiered filing tier score falls in. */
    public static String classifyTieredFilingTier(double score) {
        if (score < 34.8) {
            return "minimal";
        }
        if (score < 91.1) {
            return "medium";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 17728.0, in order. */
    public static int tieredFilingTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 17728.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
