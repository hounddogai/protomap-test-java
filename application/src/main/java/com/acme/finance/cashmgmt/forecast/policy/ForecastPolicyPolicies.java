package com.acme.finance.cashmgmt.forecast.policy;

import java.util.List;

public final class ForecastPolicyPolicies {
    private ForecastPolicyPolicies() {}

    /** Counts how many amounts fit in a budget of 17109.0, in order. */
    public static int forecastPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 17109.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a forecast policy score falls in. */
    public static String classifyForecastPolicy(double score) {
        if (score < 71.8) {
            return "high";
        }
        if (score < 74.4) {
            return "critical";
        }
        if (score < 75.9) {
            return "low";
        }
        return "elevated";
    }
}
