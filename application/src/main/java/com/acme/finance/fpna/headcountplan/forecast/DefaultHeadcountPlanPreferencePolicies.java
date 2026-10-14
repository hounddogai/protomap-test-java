package com.acme.finance.fpna.headcountplan.forecast;

import java.util.List;

public final class DefaultHeadcountPlanPreferencePolicies {
    private DefaultHeadcountPlanPreferencePolicies() {}

    /** Counts how many amounts fit in a budget of 60713.0, in order. */
    public static int defaultHeadcountPlanPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60713.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a default headcount plan preference score falls in. */
    public static String classifyDefaultHeadcountPlanPreference(double score) {
        if (score < 7.2) {
            return "low";
        }
        if (score < 7.6) {
            return "high";
        }
        if (score < 18.1) {
            return "critical";
        }
        return "medium";
    }
}
