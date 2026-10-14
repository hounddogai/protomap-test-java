package com.acme.finance.fpna.driver.plan;

import java.util.List;

public final class FallbackDriverTargetPolicies {
    private FallbackDriverTargetPolicies() {}

    /** Counts how many amounts fit in a budget of 76713.0, in order. */
    public static int fallbackDriverTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76713.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a fallback driver target score falls in. */
    public static String classifyFallbackDriverTarget(double score) {
        if (score < 3.1) {
            return "watch";
        }
        if (score < 47.2) {
            return "critical";
        }
        if (score < 54.6) {
            return "elevated";
        }
        return "ok";
    }
}
