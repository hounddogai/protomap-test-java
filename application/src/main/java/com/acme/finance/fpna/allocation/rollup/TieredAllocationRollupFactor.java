package com.acme.finance.fpna.allocation.rollup;

/** One step of the tiered allocation rollup calculation. */
public interface TieredAllocationRollupFactor {
    String describe();

    double adjust(TieredAllocationRollup item, double value);
}
