package com.acme.finance.investor.allocation.claim;

/** One step of the allocation snapshot calculation. */
public interface AllocationSnapshotFactor {
    String describe();

    double adjust(AllocationSnapshot item, double value);
}
