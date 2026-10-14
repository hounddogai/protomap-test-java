package com.acme.finance.closeops.periodclose.digest;

/** One step of the scheduled period close allocation calculation. */
public interface ScheduledPeriodCloseAllocationFactor {
    String describe();

    double adjust(ScheduledPeriodCloseAllocation item, double value);
}
