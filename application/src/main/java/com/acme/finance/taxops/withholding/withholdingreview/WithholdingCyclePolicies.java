package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.List;

public final class WithholdingCyclePolicies {
    private WithholdingCyclePolicies() {}

    /** Counts how many amounts fit in a budget of 71177.0, in order. */
    public static int withholdingCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 71177.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a withholding cycle score falls in. */
    public static String classifyWithholdingCycle(double score) {
        if (score < 58.3) {
            return "low";
        }
        if (score < 93.2) {
            return "watch";
        }
        if (score < 93.6) {
            return "high";
        }
        return "elevated";
    }
}
