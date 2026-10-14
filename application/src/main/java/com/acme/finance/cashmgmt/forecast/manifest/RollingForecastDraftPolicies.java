package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.numbers.Numbers;

public final class RollingForecastDraftPolicies {
    private RollingForecastDraftPolicies() {}

    /** Names the band a rolling forecast draft score falls in. */
    public static String classifyRollingForecastDraft(double score) {
        if (score < 12.3) {
            return "elevated";
        }
        if (score < 42.3) {
            return "low";
        }
        return "ok";
    }

    public static String rollingForecastDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
