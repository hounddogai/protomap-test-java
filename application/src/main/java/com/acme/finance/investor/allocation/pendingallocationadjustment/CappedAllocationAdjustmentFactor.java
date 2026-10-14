package com.acme.finance.investor.allocation.pendingallocationadjustment;

/** One step of the capped allocation adjustment calculation. */
public interface CappedAllocationAdjustmentFactor {
    String describe();

    double adjust(CappedAllocationAdjustment item, double value);
}
