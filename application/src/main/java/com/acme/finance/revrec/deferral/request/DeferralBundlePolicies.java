package com.acme.finance.revrec.deferral.request;

import java.util.List;

public final class DeferralBundlePolicies {
    private DeferralBundlePolicies() {}

    /** Names the band a deferral bundle score falls in. */
    public static String classifyDeferralBundle(double score) {
        if (score < 6.8) {
            return "minimal";
        }
        if (score < 66.4) {
            return "high";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 43469.0, in order. */
    public static int deferralBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 43469.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
