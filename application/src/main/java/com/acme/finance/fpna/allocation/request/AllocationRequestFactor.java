package com.acme.finance.fpna.allocation.request;

/** One step of the allocation request calculation. */
public interface AllocationRequestFactor {
    String describe();

    double adjust(AllocationRequest item, double value);
}
