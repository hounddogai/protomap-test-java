package com.acme.finance.closeops.periodclose.closeallocation;

/** One step of the strict period close milestone calculation. */
public interface StrictPeriodCloseMilestoneFactor {
    String describe();

    double adjust(StrictPeriodCloseMilestone item, double value);
}
