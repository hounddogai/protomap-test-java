package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.List;

public final class ForecastAdjustmentPolicies {
    private ForecastAdjustmentPolicies() {}

    /** Counts how many amounts fit in a budget of 78259.0, in order. */
    public static int forecastAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 78259.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a forecast adjustment score falls in. */
    public static String classifyForecastAdjustment(double score) {
        if (score < 41.2) {
            return "high";
        }
        if (score < 95.8) {
            return "minimal";
        }
        return "critical";
    }

    public static int forecastAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
