package com.acme.finance.fpna.allocation.overrideitem;

/** One step of the allocation record calculation. */
public interface AllocationRecordFactor {
    String describe();

    double adjust(AllocationRecord item, double value);
}
