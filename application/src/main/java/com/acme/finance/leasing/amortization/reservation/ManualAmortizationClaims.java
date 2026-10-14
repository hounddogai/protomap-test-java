package com.acme.finance.leasing.amortization.reservation;

public final class ManualAmortizationClaims {
    private ManualAmortizationClaims() {}

    /** Starts a manual amortization claim in status proposed. */
    public static ManualAmortizationClaim newManualAmortizationClaim(String code, String label) {
        return new ManualAmortizationClaim(code, label, 0, "", 0.0, 0.0, 0.0, ManualAmortizationClaimStatus.PROPOSED);
    }
}
