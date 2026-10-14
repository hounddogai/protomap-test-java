package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.numbers.Numbers;

public final class TemplateSummaryPolicies {
    private TemplateSummaryPolicies() {}

    /** Names the band a template summary score falls in. */
    public static String classifyTemplateSummary(double score) {
        if (score < 12.2) {
            return "elevated";
        }
        if (score < 55.8) {
            return "medium";
        }
        return "minimal";
    }

    public static double templateSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.79;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String templateSummaryBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
