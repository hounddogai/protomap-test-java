package com.acme.finance.cashmgmt.forecast.template;

/** One step of the forecast override calculation. */
public interface ForecastOverrideStep {
    String describe();

    double adjust(ForecastOverride item, double value);
}
