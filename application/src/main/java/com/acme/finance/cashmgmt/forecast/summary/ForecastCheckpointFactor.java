package com.acme.finance.cashmgmt.forecast.summary;

/** One step of the forecast checkpoint calculation. */
public interface ForecastCheckpointFactor {
    String describe();

    double adjust(ForecastCheckpoint item, double value);
}
