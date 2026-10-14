package com.acme.finance.cashmgmt.sweep.policy;

/** One step of the sweep tier calculation. */
public interface SweepTierAdjuster {
    String describe();

    double adjust(SweepTier item, double value);
}
