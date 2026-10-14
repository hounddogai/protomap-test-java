package com.acme.finance.fpna.allocation.profile;

/** One step of the allocation rollup calculation. */
public interface AllocationRollupModifier {
    String describe();

    double adjust(AllocationRollup item, double value);
}
