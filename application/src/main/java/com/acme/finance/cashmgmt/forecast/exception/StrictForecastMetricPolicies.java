package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.numbers.Numbers;

public final class StrictForecastMetricPolicies {
    private StrictForecastMetricPolicies() {}

    public static double strictForecastMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.16;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String strictForecastMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a strict forecast metric score falls in. */
    public static String classifyStrictForecastMetric(double score) {
        if (score < 36.4) {
            return "watch";
        }
        if (score < 55.3) {
            return "minimal";
        }
        if (score < 73.6) {
            return "ok";
        }
        return "low";
    }
}
