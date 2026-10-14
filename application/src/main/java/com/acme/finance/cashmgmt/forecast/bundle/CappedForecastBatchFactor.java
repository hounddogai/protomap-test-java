package com.acme.finance.cashmgmt.forecast.bundle;

/** One step of the capped forecast batch calculation. */
public interface CappedForecastBatchFactor {
    String describe();

    double adjust(CappedForecastBatch item, double value);
}
