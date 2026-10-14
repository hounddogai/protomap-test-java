package com.acme.finance.fpna.allocation.allocationoverride;

/** One step of the tiered allocation override calculation. */
public interface TieredAllocationOverrideModifier {
    String describe();

    double adjust(TieredAllocationOverride item, double value);
}
