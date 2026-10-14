package com.acme.finance.fpna.allocation.overrideitem;

/** One step of the weighted allocation entry calculation. */
public interface WeightedAllocationEntryStep {
    String describe();

    double adjust(WeightedAllocationEntry item, double value);
}
