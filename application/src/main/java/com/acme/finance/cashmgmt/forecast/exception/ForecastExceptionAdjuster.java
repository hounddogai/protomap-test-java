package com.acme.finance.cashmgmt.forecast.exception;

/** One step of the forecast exception calculation. */
public interface ForecastExceptionAdjuster {
    String describe();

    double adjust(ForecastException item, double value);
}
