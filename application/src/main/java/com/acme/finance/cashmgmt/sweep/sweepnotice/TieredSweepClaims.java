package com.acme.finance.cashmgmt.sweep.sweepnotice;

public final class TieredSweepClaims {
    private TieredSweepClaims() {}

    /** Starts a tiered sweep claim in status requested. */
    public static TieredSweepClaim newTieredSweepClaim(String code, String name) {
        return new TieredSweepClaim(code, name, 0.0, "", "", 0, false, "", "", 0, TieredSweepClaimStatus.REQUESTED);
    }
}
