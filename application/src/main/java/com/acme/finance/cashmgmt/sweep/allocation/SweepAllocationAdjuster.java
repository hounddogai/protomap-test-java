package com.acme.finance.cashmgmt.sweep.allocation;

/** One step of the sweep allocation calculation. */
public interface SweepAllocationAdjuster {
    String describe();

    double adjust(SweepAllocation item, double value);
}
