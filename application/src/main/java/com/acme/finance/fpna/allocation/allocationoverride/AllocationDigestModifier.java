package com.acme.finance.fpna.allocation.allocationoverride;

/** One step of the allocation digest calculation. */
public interface AllocationDigestModifier {
    String describe();

    double adjust(AllocationDigest item, double value);
}
