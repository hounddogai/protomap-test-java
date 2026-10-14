package com.acme.finance.fpna.allocation.estimate;

/** One step of the allocation snapshot calculation. */
public interface AllocationSnapshotAdjuster {
    String describe();

    double adjust(AllocationSnapshot item, double value);
}
