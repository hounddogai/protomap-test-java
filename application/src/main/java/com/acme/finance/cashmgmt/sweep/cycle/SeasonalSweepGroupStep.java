package com.acme.finance.cashmgmt.sweep.cycle;

/** One step of the seasonal sweep group calculation. */
public interface SeasonalSweepGroupStep {
    String describe();

    double adjust(SeasonalSweepGroup item, double value);
}
