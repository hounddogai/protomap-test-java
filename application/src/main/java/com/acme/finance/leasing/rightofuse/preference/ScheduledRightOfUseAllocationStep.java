package com.acme.finance.leasing.rightofuse.preference;

/** One step of the scheduled right of use allocation calculation. */
public interface ScheduledRightOfUseAllocationStep {
    String describe();

    double adjust(ScheduledRightOfUseAllocation item, double value);
}
