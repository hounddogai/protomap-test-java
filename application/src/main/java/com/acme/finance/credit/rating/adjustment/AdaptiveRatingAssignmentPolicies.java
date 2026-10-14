package com.acme.finance.credit.rating.adjustment;

import java.util.List;

public final class AdaptiveRatingAssignmentPolicies {
    private AdaptiveRatingAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 89516.0, in order. */
    public static int adaptiveRatingAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89516.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a adaptive rating assignment score falls in. */
    public static String classifyAdaptiveRatingAssignment(double score) {
        if (score < 33.8) {
            return "critical";
        }
        if (score < 68.6) {
            return "low";
        }
        return "ok";
    }
}
