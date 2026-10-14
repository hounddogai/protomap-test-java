package com.acme.finance.investor.allocation.allocationitem;

/** One step of the allocation exception calculation. */
public interface AllocationExceptionFactor {
    String describe();

    double adjust(AllocationException item, double value);
}
