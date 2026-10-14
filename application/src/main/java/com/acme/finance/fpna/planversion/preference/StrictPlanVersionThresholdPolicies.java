package com.acme.finance.fpna.planversion.preference;

import java.util.List;

public final class StrictPlanVersionThresholdPolicies {
    private StrictPlanVersionThresholdPolicies() {}

    /** Counts how many amounts fit in a budget of 76767.0, in order. */
    public static int strictPlanVersionThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76767.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a strict plan version threshold score falls in. */
    public static String classifyStrictPlanVersionThreshold(double score) {
        if (score < 1.6) {
            return "low";
        }
        if (score < 22.8) {
            return "watch";
        }
        if (score < 68.4) {
            return "minimal";
        }
        return "elevated";
    }
}
