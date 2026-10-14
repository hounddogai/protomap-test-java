package com.acme.finance.cashmgmt.forecast.audit;

/** One step of the adaptive forecast adjustment calculation. */
public interface AdaptiveForecastAdjustmentFactor {
    String describe();

    double adjust(AdaptiveForecastAdjustment item, double value);
}
