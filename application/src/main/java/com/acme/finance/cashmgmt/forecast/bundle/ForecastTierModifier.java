package com.acme.finance.cashmgmt.forecast.bundle;

/** One step of the forecast tier calculation. */
public interface ForecastTierModifier {
    String describe();

    double adjust(ForecastTier item, double value);
}
