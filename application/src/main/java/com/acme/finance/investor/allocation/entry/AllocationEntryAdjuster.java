package com.acme.finance.investor.allocation.entry;

/** One step of the allocation entry calculation. */
public interface AllocationEntryAdjuster {
    String describe();

    double adjust(AllocationEntry item, double value);
}
