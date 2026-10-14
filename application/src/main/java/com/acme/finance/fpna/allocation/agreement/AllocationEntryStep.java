package com.acme.finance.fpna.allocation.agreement;

/** One step of the allocation entry calculation. */
public interface AllocationEntryStep {
    String describe();

    double adjust(AllocationEntry item, double value);
}
