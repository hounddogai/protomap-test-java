package com.acme.finance.cashmgmt.forecast.slot;

/** One step of the forecast schedule calculation. */
public interface ForecastScheduleFactor {
    String describe();

    double adjust(ForecastSchedule item, double value);
}
