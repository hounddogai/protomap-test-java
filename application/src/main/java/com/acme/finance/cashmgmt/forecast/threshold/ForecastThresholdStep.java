package com.acme.finance.cashmgmt.forecast.threshold;

/** One step of the forecast threshold calculation. */
public interface ForecastThresholdStep {
    String describe();

    double adjust(ForecastThreshold item, double value);
}
