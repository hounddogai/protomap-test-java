package com.acme.finance.leasing.rightofuse.checkpoint;

/** One step of the pending right of use allocation calculation. */
public interface PendingRightOfUseAllocationModifier {
    String describe();

    double adjust(PendingRightOfUseAllocation item, double value);
}
