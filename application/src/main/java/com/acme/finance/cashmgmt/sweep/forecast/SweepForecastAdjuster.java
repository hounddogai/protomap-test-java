package com.acme.finance.cashmgmt.sweep.forecast;

/** One step of the sweep forecast calculation. */
public interface SweepForecastAdjuster {
    String describe();

    double adjust(SweepForecast item, double value);
}
