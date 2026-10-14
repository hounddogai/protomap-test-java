package com.acme.finance.fpna.allocation.manifest;

/** One step of the allocation checkpoint calculation. */
public interface AllocationCheckpointAdjuster {
    String describe();

    double adjust(AllocationCheckpoint item, double value);
}
