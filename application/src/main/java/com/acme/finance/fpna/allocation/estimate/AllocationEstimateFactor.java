package com.acme.finance.fpna.allocation.estimate;

/** One step of the allocation estimate calculation. */
public interface AllocationEstimateFactor {
    String describe();

    double adjust(AllocationEstimate item, double value);
}
