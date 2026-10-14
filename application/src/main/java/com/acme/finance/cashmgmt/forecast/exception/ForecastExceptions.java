package com.acme.finance.cashmgmt.forecast.exception;

public final class ForecastExceptions {
    private ForecastExceptions() {}

    /** Starts a forecast exception in status new. */
    public static ForecastException newForecastException(String code, String label) {
        return new ForecastException(code, label, 0.0, 0.0, 0, "", 0, ForecastExceptionStatus.NEW);
    }
}
