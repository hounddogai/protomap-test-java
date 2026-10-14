package com.acme.finance.cashmgmt.sweep.notice;

/** One step of the seasonal sweep threshold calculation. */
public interface SeasonalSweepThresholdStep {
    String describe();

    double adjust(SeasonalSweepThreshold item, double value);
}
