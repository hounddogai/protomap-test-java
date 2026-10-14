package com.acme.finance.investor.allocation.variance;

/** One step of the allocation override calculation. */
public interface AllocationOverrideAdjuster {
    String describe();

    double adjust(AllocationOverride item, double value);
}
