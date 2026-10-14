package com.acme.finance.cashmgmt.forecast.adjustment;

/** One step of the forecast adjustment calculation. */
public interface ForecastAdjustmentFactor {
    String describe();

    double adjust(ForecastAdjustment item, double value);
}
