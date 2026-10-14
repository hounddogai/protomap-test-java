package com.acme.finance.fpna.allocation.estimate;

/** One step of the allocation segment calculation. */
public interface AllocationSegmentAdjuster {
    String describe();

    double adjust(AllocationSegment item, double value);
}
