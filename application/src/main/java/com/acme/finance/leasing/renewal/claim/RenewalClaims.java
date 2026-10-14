package com.acme.finance.leasing.renewal.claim;

public final class RenewalClaims {
    private RenewalClaims() {}

    /** Starts a renewal claim in status new. */
    public static RenewalClaim newRenewalClaim(String code, String label) {
        return new RenewalClaim(code, label, 0.0, 0.0, 0.0, 0, false, RenewalClaimStatus.NEW);
    }
}
