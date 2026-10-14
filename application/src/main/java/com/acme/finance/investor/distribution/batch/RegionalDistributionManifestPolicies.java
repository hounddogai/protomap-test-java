package com.acme.finance.investor.distribution.batch;

import java.util.List;

public final class RegionalDistributionManifestPolicies {
    private RegionalDistributionManifestPolicies() {}

    /** Names the band a regional distribution manifest score falls in. */
    public static String classifyRegionalDistributionManifest(double score) {
        if (score < 14.0) {
            return "minimal";
        }
        if (score < 20.4) {
            return "watch";
        }
        if (score < 87.4) {
            return "medium";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 91794.0, in order. */
    public static int regionalDistributionManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 91794.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
