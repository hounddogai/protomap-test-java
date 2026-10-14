package com.acme.finance.cashmgmt.sweep.sweepnotice;

/** One step of the primary sweep forecast calculation. */
public interface PrimarySweepForecastModifier {
    String describe();

    double adjust(PrimarySweepForecast item, double value);
}
