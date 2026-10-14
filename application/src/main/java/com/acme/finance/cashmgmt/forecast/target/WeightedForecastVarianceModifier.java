package com.acme.finance.cashmgmt.forecast.target;

/** One step of the weighted forecast variance calculation. */
public interface WeightedForecastVarianceModifier {
    String describe();

    double adjust(WeightedForecastVariance item, double value);
}
