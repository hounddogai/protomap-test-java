package com.acme.finance.cashmgmt.forecast.exception;

public final class ForecastVariances {
    private ForecastVariances() {}

    /** Starts a forecast variance in status created. */
    public static ForecastVariance newForecastVariance(String code, String title) {
        return new ForecastVariance(code, title, "", 0, false, 0, 0, "", ForecastVarianceStatus.CREATED);
    }
}
