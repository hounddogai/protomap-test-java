package com.acme.finance.cashmgmt.forecast.exception;

/** One step of the forecast variance calculation. */
public interface ForecastVarianceStep {
    String describe();

    double adjust(ForecastVariance item, double value);
}
