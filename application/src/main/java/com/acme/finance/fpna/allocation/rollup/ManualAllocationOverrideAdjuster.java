package com.acme.finance.fpna.allocation.rollup;

/** One step of the manual allocation override calculation. */
public interface ManualAllocationOverrideAdjuster {
    String describe();

    double adjust(ManualAllocationOverride item, double value);
}
