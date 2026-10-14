package com.acme.finance.cashmgmt.forecast.estimate;

/** One step of the weighted forecast cycle calculation. */
public interface WeightedForecastCycleAdjuster {
    String describe();

    double adjust(WeightedForecastCycle item, double value);
}
