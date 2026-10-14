package com.acme.finance.investor.nav.tier;

import java.util.List;

public final class NavBaselinePolicies {
    private NavBaselinePolicies() {}

    /** Names the band a nav baseline score falls in. */
    public static String classifyNavBaseline(double score) {
        if (score < 32.7) {
            return "critical";
        }
        if (score < 32.9) {
            return "elevated";
        }
        if (score < 54.8) {
            return "medium";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 65692.0, in order. */
    public static int navBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 65692.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
