package com.acme.finance.cashmgmt.forecast.manifest;

/** One step of the tiered forecast metric calculation. */
public interface TieredForecastMetricModifier {
    String describe();

    double adjust(TieredForecastMetric item, double value);
}
