package com.acme.finance.investor.allocation.variance;

/** One step of the allocation notice calculation. */
public interface AllocationNoticeFactor {
    String describe();

    double adjust(AllocationNotice item, double value);
}
