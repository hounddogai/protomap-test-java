package com.acme.finance.closeops.accrual.accrualassignment;

public final class RegionalAccrualClaims {
    private RegionalAccrualClaims() {}

    /** Starts a regional accrual claim in status new. */
    public static RegionalAccrualClaim newRegionalAccrualClaim(String code, String name) {
        return new RegionalAccrualClaim(code, name, 0, 0.0, 0, 0.0, 0, "", "", 0, RegionalAccrualClaimStatus.NEW);
    }
}
