package com.acme.finance.cashmgmt.sweep.slot;

/** One step of the sweep variance calculation. */
public interface SweepVarianceStep {
    String describe();

    double adjust(SweepVariance item, double value);
}
