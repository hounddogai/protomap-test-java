package com.acme.finance.fpna.allocation.allocationslot;

/** One step of the fallback allocation override calculation. */
public interface FallbackAllocationOverrideModifier {
    String describe();

    double adjust(FallbackAllocationOverride item, double value);
}
