package com.acme.finance.investor.allocation.metric;

/** One step of the allocation tier calculation. */
public interface AllocationTierStep {
    String describe();

    double adjust(AllocationTier item, double value);
}
