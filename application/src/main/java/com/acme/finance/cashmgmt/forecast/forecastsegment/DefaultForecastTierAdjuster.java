package com.acme.finance.cashmgmt.forecast.forecastsegment;

/** One step of the default forecast tier calculation. */
public interface DefaultForecastTierAdjuster {
    String describe();

    double adjust(DefaultForecastTier item, double value);
}
