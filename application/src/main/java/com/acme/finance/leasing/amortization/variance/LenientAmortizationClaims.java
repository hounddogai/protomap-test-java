package com.acme.finance.leasing.amortization.variance;

public final class LenientAmortizationClaims {
    private LenientAmortizationClaims() {}

    /** Starts a lenient amortization claim in status draft. */
    public static LenientAmortizationClaim newLenientAmortizationClaim(String code, String label) {
        return new LenientAmortizationClaim(code, label, "", 0.0, 0, "", 0.0, 0, LenientAmortizationClaimStatus.DRAFT);
    }
}
