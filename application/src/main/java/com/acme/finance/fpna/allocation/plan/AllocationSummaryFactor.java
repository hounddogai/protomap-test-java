package com.acme.finance.fpna.allocation.plan;

/** One step of the allocation summary calculation. */
public interface AllocationSummaryFactor {
    String describe();

    double adjust(AllocationSummary item, double value);
}
