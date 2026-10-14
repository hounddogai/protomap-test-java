package com.acme.finance.investor.allocation.profile;

public final class AllocationProfiles {
    private AllocationProfiles() {}

    /** Starts a allocation profile in status created. */
    public static AllocationProfile newAllocationProfile(String code, String name) {
        return new AllocationProfile(
                code,
                name,
                0.0,
                "",
                0.0,
                "",
                "",
                "",
                0.0,
                0.0,
                "",
                AllocationProfileStatus.CREATED);
    }
}
