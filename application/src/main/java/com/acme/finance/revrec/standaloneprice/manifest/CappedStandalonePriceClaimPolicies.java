package com.acme.finance.revrec.standaloneprice.manifest;

import java.util.List;

public final class CappedStandalonePriceClaimPolicies {
    private CappedStandalonePriceClaimPolicies() {}

    /** Names the band a capped standalone price claim score falls in. */
    public static String classifyCappedStandalonePriceClaim(double score) {
        if (score < 20.8) {
            return "minimal";
        }
        if (score < 72.8) {
            return "elevated";
        }
        if (score < 81.2) {
            return "low";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 91825.0, in order. */
    public static int cappedStandalonePriceClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 91825.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
