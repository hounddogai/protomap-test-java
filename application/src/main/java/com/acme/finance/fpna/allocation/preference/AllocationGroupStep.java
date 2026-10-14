package com.acme.finance.fpna.allocation.preference;

/** One step of the allocation group calculation. */
public interface AllocationGroupStep {
    String describe();

    double adjust(AllocationGroup item, double value);
}
