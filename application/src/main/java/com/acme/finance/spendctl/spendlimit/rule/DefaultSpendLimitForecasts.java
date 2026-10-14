package com.acme.finance.spendctl.spendlimit.rule;

public final class DefaultSpendLimitForecasts {
    private DefaultSpendLimitForecasts() {}

    /** Starts a default spend limit forecast in status proposed. */
    public static DefaultSpendLimitForecast newDefaultSpendLimitForecast(String code, String name) {
        return new DefaultSpendLimitForecast(
                code,
                name,
                0.0,
                0,
                0.0,
                "",
                0,
                0,
                0,
                0.0,
                0.0,
                DefaultSpendLimitForecastStatus.PROPOSED);
    }
}
