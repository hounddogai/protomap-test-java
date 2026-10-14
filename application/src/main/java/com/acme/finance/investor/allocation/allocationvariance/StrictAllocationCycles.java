package com.acme.finance.investor.allocation.allocationvariance;

public final class StrictAllocationCycles {
    private StrictAllocationCycles() {}

    /** Starts a strict allocation cycle in status idle. */
    public static StrictAllocationCycle newStrictAllocationCycle(String code, String label) {
        return new StrictAllocationCycle(code, label, 0.0, "", 0, "", StrictAllocationCycleStatus.IDLE);
    }
}
