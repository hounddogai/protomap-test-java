package com.acme.finance.investor.allocation.assignment;

/** One step of the allocation bundle calculation. */
public interface AllocationBundleAdjuster {
    String describe();

    double adjust(AllocationBundle item, double value);
}
