package com.acme.finance.fpna.allocation.mapping;

/** One step of the scheduled allocation profile calculation. */
public interface ScheduledAllocationProfileAdjuster {
    String describe();

    double adjust(ScheduledAllocationProfile item, double value);
}
