package com.acme.finance.investor.allocation.proposal;

/** One step of the allocation preference calculation. */
public interface AllocationPreferenceFactor {
    String describe();

    double adjust(AllocationPreference item, double value);
}
