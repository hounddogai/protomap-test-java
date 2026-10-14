package com.acme.finance.leasing.remeasurement.metric;

import java.util.List;

public final class FallbackRemeasurementTemplatePolicies {
    private FallbackRemeasurementTemplatePolicies() {}

    /** Names the band a fallback remeasurement template score falls in. */
    public static String classifyFallbackRemeasurementTemplate(double score) {
        if (score < 4.0) {
            return "watch";
        }
        if (score < 15.7) {
            return "low";
        }
        if (score < 21.7) {
            return "medium";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 23313.0, in order. */
    public static int fallbackRemeasurementTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 23313.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
