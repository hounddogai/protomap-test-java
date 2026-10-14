package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.numbers.Numbers;

public final class LegacyCapitalCallForecastPolicies {
    private LegacyCapitalCallForecastPolicies() {}

    /** Names the band a legacy capital call forecast score falls in. */
    public static String classifyLegacyCapitalCallForecast(double score) {
        if (score < 53.6) {
            return "minimal";
        }
        if (score < 70.4) {
            return "ok";
        }
        if (score < 95.3) {
            return "elevated";
        }
        return "medium";
    }

    public static String legacyCapitalCallForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
