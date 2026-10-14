package com.acme.finance.fpna.allocation.policy;

/** One step of the allocation baseline calculation. */
public interface AllocationBaselineAdjuster {
    String describe();

    double adjust(AllocationBaseline item, double value);
}
