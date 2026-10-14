package com.acme.finance.cashmgmt.forecast.slot;

/** One step of the forecast record calculation. */
public interface ForecastRecordFactor {
    String describe();

    double adjust(ForecastRecord item, double value);
}
