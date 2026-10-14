package com.acme.finance.fpna.allocation.profile;

/** One step of the capped allocation profile calculation. */
public interface CappedAllocationProfileModifier {
    String describe();

    double adjust(CappedAllocationProfile item, double value);
}
