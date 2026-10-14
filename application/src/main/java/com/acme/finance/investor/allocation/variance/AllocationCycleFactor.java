package com.acme.finance.investor.allocation.variance;

/** One step of the allocation cycle calculation. */
public interface AllocationCycleFactor {
    String describe();

    double adjust(AllocationCycle item, double value);
}
