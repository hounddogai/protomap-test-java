package com.acme.finance.cashmgmt.forecast.plan;

/** One step of the forecast metric calculation. */
public interface ForecastMetricModifier {
    String describe();

    double adjust(ForecastMetric item, double value);
}
