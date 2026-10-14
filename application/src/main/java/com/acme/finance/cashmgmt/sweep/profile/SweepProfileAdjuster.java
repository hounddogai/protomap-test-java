package com.acme.finance.cashmgmt.sweep.profile;

/** One step of the sweep profile calculation. */
public interface SweepProfileAdjuster {
    String describe();

    double adjust(SweepProfile item, double value);
}
