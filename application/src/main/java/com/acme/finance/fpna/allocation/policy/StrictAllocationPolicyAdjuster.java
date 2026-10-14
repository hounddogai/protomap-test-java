package com.acme.finance.fpna.allocation.policy;

/** One step of the strict allocation policy calculation. */
public interface StrictAllocationPolicyAdjuster {
    String describe();

    double adjust(StrictAllocationPolicy item, double value);
}
