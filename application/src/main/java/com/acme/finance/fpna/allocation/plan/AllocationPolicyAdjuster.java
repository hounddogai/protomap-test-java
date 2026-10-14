package com.acme.finance.fpna.allocation.plan;

/** One step of the allocation policy calculation. */
public interface AllocationPolicyAdjuster {
    String describe();

    double adjust(AllocationPolicy item, double value);
}
