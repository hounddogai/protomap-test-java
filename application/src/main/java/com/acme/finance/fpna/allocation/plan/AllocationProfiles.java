package com.acme.finance.fpna.allocation.plan;

public final class AllocationProfiles {
    private AllocationProfiles() {}

    /** Starts a allocation profile in status requested. */
    public static AllocationProfile newAllocationProfile(String code, String label) {
        return new AllocationProfile(code, label, 0, 0.0, "", false, "", "", 0, AllocationProfileStatus.REQUESTED);
    }
}
