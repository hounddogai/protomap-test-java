package com.acme.finance.leasing.rightofuse.usetier;

/** One step of the right of use allocation calculation. */
public interface RightOfUseAllocationFactor {
    String describe();

    double adjust(RightOfUseAllocation item, double value);
}
