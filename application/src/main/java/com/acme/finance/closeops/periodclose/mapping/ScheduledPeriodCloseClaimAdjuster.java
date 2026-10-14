package com.acme.finance.closeops.periodclose.mapping;

/** One step of the scheduled period close claim calculation. */
public interface ScheduledPeriodCloseClaimAdjuster {
    String describe();

    double adjust(ScheduledPeriodCloseClaim item, double value);
}
