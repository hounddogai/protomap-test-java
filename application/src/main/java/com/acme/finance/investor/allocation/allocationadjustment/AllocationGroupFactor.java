package com.acme.finance.investor.allocation.allocationadjustment;

/** One step of the allocation group calculation. */
public interface AllocationGroupFactor {
    String describe();

    double adjust(AllocationGroup item, double value);
}
