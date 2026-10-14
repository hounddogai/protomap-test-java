package com.acme.finance.investor.allocation.allocationvariance;

/** One step of the strict allocation cycle calculation. */
public interface StrictAllocationCycleStep {
    String describe();

    double adjust(StrictAllocationCycle item, double value);
}
