package com.acme.finance.closeops.accrual.slot;

public final class TieredAccrualClaims {
    private TieredAccrualClaims() {}

    /** Starts a tiered accrual claim in status new. */
    public static TieredAccrualClaim newTieredAccrualClaim(String code, String name) {
        return new TieredAccrualClaim(code, name, "", 0, 0, "", 0, "", 0.0, 0, false, TieredAccrualClaimStatus.NEW);
    }
}
