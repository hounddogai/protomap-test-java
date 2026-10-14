package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.numbers.Numbers;

public final class SeasonalHeadcountPlanForecastPolicies {
    private SeasonalHeadcountPlanForecastPolicies() {}

    /** Names the band a seasonal headcount plan forecast score falls in. */
    public static String classifySeasonalHeadcountPlanForecast(double score) {
        if (score < 42.4) {
            return "critical";
        }
        if (score < 44.3) {
            return "watch";
        }
        if (score < 92.2) {
            return "elevated";
        }
        return "low";
    }

    public static String seasonalHeadcountPlanForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
