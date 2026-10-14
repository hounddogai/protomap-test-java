package com.acme.finance.fpna.allocation.estimate;

/** One step of the allocation threshold calculation. */
public interface AllocationThresholdModifier {
    String describe();

    double adjust(AllocationThreshold item, double value);
}
