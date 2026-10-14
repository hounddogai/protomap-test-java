package com.acme.finance.regreport.filing.metric;

import java.util.List;

public final class RollingFilingMetricPolicies {
    private RollingFilingMetricPolicies() {}

    /** Counts how many amounts fit in a budget of 93170.0, in order. */
    public static int rollingFilingMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 93170.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int rollingFilingMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Names the band a rolling filing metric score falls in. */
    public static String classifyRollingFilingMetric(double score) {
        if (score < 34.5) {
            return "elevated";
        }
        if (score < 38.3) {
            return "ok";
        }
        if (score < 76.9) {
            return "minimal";
        }
        if (score < 99.1) {
            return "high";
        }
        return "watch";
    }
}
