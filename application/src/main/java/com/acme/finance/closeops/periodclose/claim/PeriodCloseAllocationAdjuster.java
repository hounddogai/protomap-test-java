package com.acme.finance.closeops.periodclose.claim;

/** One step of the period close allocation calculation. */
public interface PeriodCloseAllocationAdjuster {
    String describe();

    double adjust(PeriodCloseAllocation item, double value);
}
