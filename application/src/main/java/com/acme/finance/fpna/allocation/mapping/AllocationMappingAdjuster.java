package com.acme.finance.fpna.allocation.mapping;

/** One step of the allocation mapping calculation. */
public interface AllocationMappingAdjuster {
    String describe();

    double adjust(AllocationMapping item, double value);
}
