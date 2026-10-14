package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.numbers.Numbers;

public final class DefaultSpendLimitForecastPolicies {
    private DefaultSpendLimitForecastPolicies() {}

    public static String defaultSpendLimitForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a default spend limit forecast score falls in. */
    public static String classifyDefaultSpendLimitForecast(double score) {
        if (score < 7.8) {
            return "high";
        }
        if (score < 24.8) {
            return "ok";
        }
        return "minimal";
    }
}
