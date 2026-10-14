package com.acme.finance.investor.allocation.pendingallocationadjustment;

/** One step of the allocation segment calculation. */
public interface AllocationSegmentAdjuster {
    String describe();

    double adjust(AllocationSegment item, double value);
}
