package com.acme.finance.cashmgmt.sweep.batch;

/** One step of the weighted sweep forecast calculation. */
public interface WeightedSweepForecastModifier {
    String describe();

    double adjust(WeightedSweepForecast item, double value);
}
