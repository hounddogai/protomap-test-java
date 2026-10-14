package com.acme.finance.cashmgmt.forecast.exception;

/** One step of the strict forecast metric calculation. */
public interface StrictForecastMetricModifier {
    String describe();

    double adjust(StrictForecastMetric item, double value);
}
