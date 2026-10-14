package com.acme.finance.closeops.periodclose.allocation;

/** One step of the weighted period close allocation calculation. */
public interface WeightedPeriodCloseAllocationFactor {
    String describe();

    double adjust(WeightedPeriodCloseAllocation item, double value);
}
