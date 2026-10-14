package com.acme.finance.fpna.allocation.manifest;

/** One step of the primary allocation exception calculation. */
public interface PrimaryAllocationExceptionAdjuster {
    String describe();

    double adjust(PrimaryAllocationException item, double value);
}
