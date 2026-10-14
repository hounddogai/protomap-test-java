package com.acme.finance.fpna.allocation.request;

public final class PrimaryAllocationProfiles {
    private PrimaryAllocationProfiles() {}

    /** Starts a primary allocation profile in status created. */
    public static PrimaryAllocationProfile newPrimaryAllocationProfile(String code, String title) {
        return new PrimaryAllocationProfile(code, title, 0, 0.0, "", PrimaryAllocationProfileStatus.CREATED);
    }
}
