package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.numbers.Numbers;

public final class ForecastSchedulePolicies {
    private ForecastSchedulePolicies() {}

    public static double forecastScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.43;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String forecastScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a forecast schedule score falls in. */
    public static String classifyForecastSchedule(double score) {
        if (score < 17.0) {
            return "critical";
        }
        if (score < 21.0) {
            return "low";
        }
        if (score < 30.0) {
            return "watch";
        }
        if (score < 49.0) {
            return "high";
        }
        return "elevated";
    }
}
