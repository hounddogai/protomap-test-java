package com.acme.finance.fpna.allocation.window;

/** One step of the batched allocation snapshot calculation. */
public interface BatchedAllocationSnapshotFactor {
    String describe();

    double adjust(BatchedAllocationSnapshot item, double value);
}
