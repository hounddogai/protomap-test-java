package com.acme.finance.closeops.accrual.assignment;

public final class RollingAccrualClaims {
    private RollingAccrualClaims() {}

    /** Starts a rolling accrual claim in status created. */
    public static RollingAccrualClaim newRollingAccrualClaim(String code, String name) {
        return new RollingAccrualClaim(code, name, "", "", 0, 0, 0, "", 0.0, RollingAccrualClaimStatus.CREATED);
    }
}
