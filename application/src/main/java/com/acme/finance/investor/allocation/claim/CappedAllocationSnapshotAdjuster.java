package com.acme.finance.investor.allocation.claim;

/** One step of the capped allocation snapshot calculation. */
public interface CappedAllocationSnapshotAdjuster {
    String describe();

    double adjust(CappedAllocationSnapshot item, double value);
}
