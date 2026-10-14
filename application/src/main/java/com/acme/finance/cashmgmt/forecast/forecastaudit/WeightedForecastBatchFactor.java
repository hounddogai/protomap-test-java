package com.acme.finance.cashmgmt.forecast.forecastaudit;

/** One step of the weighted forecast batch calculation. */
public interface WeightedForecastBatchFactor {
    String describe();

    double adjust(WeightedForecastBatch item, double value);
}
