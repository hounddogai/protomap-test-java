package com.acme.finance.investor.allocation.pendingallocationadjustment;

/** One step of the allocation record calculation. */
public interface AllocationRecordStep {
    String describe();

    double adjust(AllocationRecord item, double value);
}
