package com.acme.finance.fpna.allocation.slot;

/** One step of the regional allocation profile calculation. */
public interface RegionalAllocationProfileFactor {
    String describe();

    double adjust(RegionalAllocationProfile item, double value);
}
