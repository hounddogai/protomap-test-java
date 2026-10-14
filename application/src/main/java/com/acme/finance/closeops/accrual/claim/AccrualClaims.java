package com.acme.finance.closeops.accrual.claim;

import java.util.HashMap;

public final class AccrualClaims {
    private AccrualClaims() {}

    /** Starts a accrual claim in status proposed. */
    public static AccrualClaim newAccrualClaim(String code, String label) {
        return new AccrualClaim(code, label, 0, 0.0, "", "", 0.0, "", new HashMap<>(), AccrualClaimStatus.PROPOSED);
    }
}
