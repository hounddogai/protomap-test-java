package com.acme.finance.investor.allocation.adjustment;

/** One step of the allocation digest calculation. */
public interface AllocationDigestModifier {
    String describe();

    double adjust(AllocationDigest item, double value);
}
