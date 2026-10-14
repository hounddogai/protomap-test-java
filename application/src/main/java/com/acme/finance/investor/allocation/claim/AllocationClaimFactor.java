package com.acme.finance.investor.allocation.claim;

/** One step of the allocation claim calculation. */
public interface AllocationClaimFactor {
    String describe();

    double adjust(AllocationClaim item, double value);
}
