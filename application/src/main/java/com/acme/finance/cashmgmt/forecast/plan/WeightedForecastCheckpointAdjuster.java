package com.acme.finance.cashmgmt.forecast.plan;

/** One step of the weighted forecast checkpoint calculation. */
public interface WeightedForecastCheckpointAdjuster {
    String describe();

    double adjust(WeightedForecastCheckpoint item, double value);
}
