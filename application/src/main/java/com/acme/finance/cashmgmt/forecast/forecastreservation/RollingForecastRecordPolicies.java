package com.acme.finance.cashmgmt.forecast.forecastreservation;

import com.acme.finance.kit.numbers.Numbers;

public final class RollingForecastRecordPolicies {
    private RollingForecastRecordPolicies() {}

    public static String rollingForecastRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double rollingForecastRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.65;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
