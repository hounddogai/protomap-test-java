package com.acme.finance.leasing.rightofuse.checkpoint;

public final class PendingRightOfUseAllocations {
    private PendingRightOfUseAllocations() {}

    /** Starts a pending right of use allocation in status idle. */
    public static PendingRightOfUseAllocation newPendingRightOfUseAllocation(String code, String title) {
        return new PendingRightOfUseAllocation(code, title, 0, "", 0.0, 0.0, PendingRightOfUseAllocationStatus.IDLE);
    }
}
