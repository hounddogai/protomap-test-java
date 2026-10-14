package com.acme.finance.cashmgmt.sweep.bundle;

/** One step of the sweep claim calculation. */
public interface SweepClaimAdjuster {
    String describe();

    double adjust(SweepClaim item, double value);
}
