package com.acme.finance.regreport.submission.cycle;

import java.util.List;

public final class RegionalSubmissionTierPolicies {
    private RegionalSubmissionTierPolicies() {}

    /** Names the band a regional submission tier score falls in. */
    public static String classifyRegionalSubmissionTier(double score) {
        if (score < 4.2) {
            return "low";
        }
        if (score < 9.4) {
            return "medium";
        }
        if (score < 35.1) {
            return "high";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 94258.0, in order. */
    public static int regionalSubmissionTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 94258.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
