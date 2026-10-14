package com.acme.finance.investor.allocation.cycle;

/** One step of the allocation batch calculation. */
public interface AllocationBatchFactor {
    String describe();

    double adjust(AllocationBatch item, double value);
}
