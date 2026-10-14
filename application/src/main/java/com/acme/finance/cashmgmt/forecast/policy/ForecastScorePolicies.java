package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.numbers.Numbers;

public final class ForecastScorePolicies {
    private ForecastScorePolicies() {}

    public static int forecastScoreSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static String forecastScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
