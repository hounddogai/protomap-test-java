package com.acme.finance.investor.allocation.claim;

/** One step of the allocation rollup calculation. */
public interface AllocationRollupFactor {
    String describe();

    double adjust(AllocationRollup item, double value);
}
