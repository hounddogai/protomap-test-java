package com.acme.finance.cashmgmt.forecast.segment;

/** One step of the forecast estimate calculation. */
public interface ForecastEstimateStep {
    String describe();

    double adjust(ForecastEstimate item, double value);
}
