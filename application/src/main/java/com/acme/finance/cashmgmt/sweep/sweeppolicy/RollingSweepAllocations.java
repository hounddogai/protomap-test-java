package com.acme.finance.cashmgmt.sweep.sweeppolicy;

public final class RollingSweepAllocations {
    private RollingSweepAllocations() {}

    /** Starts a rolling sweep allocation in status draft. */
    public static RollingSweepAllocation newRollingSweepAllocation(String code, String title) {
        return new RollingSweepAllocation(code, title, 0, "", "", "", 0.0, RollingSweepAllocationStatus.DRAFT);
    }
}
