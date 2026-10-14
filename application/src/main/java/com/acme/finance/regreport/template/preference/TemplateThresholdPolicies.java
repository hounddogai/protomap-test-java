package com.acme.finance.regreport.template.preference;

import java.util.List;

public final class TemplateThresholdPolicies {
    private TemplateThresholdPolicies() {}

    public static int templateThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a template threshold score falls in. */
    public static String classifyTemplateThreshold(double score) {
        if (score < 37.2) {
            return "high";
        }
        if (score < 38.8) {
            return "ok";
        }
        if (score < 87.1) {
            return "elevated";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 25985.0, in order. */
    public static int templateThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 25985.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
