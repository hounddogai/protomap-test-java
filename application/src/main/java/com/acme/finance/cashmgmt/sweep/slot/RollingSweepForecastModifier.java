package com.acme.finance.cashmgmt.sweep.slot;

/** One step of the rolling sweep forecast calculation. */
public interface RollingSweepForecastModifier {
    String describe();

    double adjust(RollingSweepForecast item, double value);
}
