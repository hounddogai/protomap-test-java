package com.acme.finance.investor.allocation.cycle;

/** One step of the scheduled allocation cycle calculation. */
public interface ScheduledAllocationCycleAdjuster {
    String describe();

    double adjust(ScheduledAllocationCycle item, double value);
}
