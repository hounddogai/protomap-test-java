package com.acme.finance.fpna.driver.rule;

import java.util.List;

public final class TieredDriverBaselinePolicies {
    private TieredDriverBaselinePolicies() {}

    /** Names the band a tiered driver baseline score falls in. */
    public static String classifyTieredDriverBaseline(double score) {
        if (score < 19.7) {
            return "minimal";
        }
        if (score < 62.8) {
            return "ok";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 51058.0, in order. */
    public static int tieredDriverBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51058.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
