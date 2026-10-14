package com.acme.finance.cashmgmt.sweep.bundle;

public final class SweepClaims {
    private SweepClaims() {}

    /** Starts a sweep claim in status open. */
    public static SweepClaim newSweepClaim(String code, String name) {
        return new SweepClaim(code, name, 0.0, "", "", "", 0, SweepClaimStatus.OPEN);
    }
}
