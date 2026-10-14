package com.acme.finance.fpna.allocation.summary;

/** One step of the seasonal allocation policy calculation. */
public interface SeasonalAllocationPolicyFactor {
    String describe();

    double adjust(SeasonalAllocationPolicy item, double value);
}
