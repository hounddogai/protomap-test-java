package com.acme.finance.fpna.allocation.profile;

public final class CappedAllocationProfiles {
    private CappedAllocationProfiles() {}

    /** Starts a capped allocation profile in status open. */
    public static CappedAllocationProfile newCappedAllocationProfile(String code, String label) {
        return new CappedAllocationProfile(code, label, 0, "", 0.0, CappedAllocationProfileStatus.OPEN);
    }
}
