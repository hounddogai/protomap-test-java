package com.acme.finance.fpna.allocation.estimate;

public final class AllocationThresholds {
    private AllocationThresholds() {}

    /** Starts a allocation threshold in status idle. */
    public static AllocationThreshold newAllocationThreshold(String code, String name) {
        return new AllocationThreshold(code, name, 0.0, "", "", AllocationThresholdStatus.IDLE);
    }
}
