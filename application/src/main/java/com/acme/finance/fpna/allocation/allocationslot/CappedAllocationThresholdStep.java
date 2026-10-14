package com.acme.finance.fpna.allocation.allocationslot;

/** One step of the capped allocation threshold calculation. */
public interface CappedAllocationThresholdStep {
    String describe();

    double adjust(CappedAllocationThreshold item, double value);
}
