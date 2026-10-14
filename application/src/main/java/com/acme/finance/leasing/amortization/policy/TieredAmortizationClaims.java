package com.acme.finance.leasing.amortization.policy;

public final class TieredAmortizationClaims {
    private TieredAmortizationClaims() {}

    /** Starts a tiered amortization claim in status new. */
    public static TieredAmortizationClaim newTieredAmortizationClaim(String code, String title) {
        return new TieredAmortizationClaim(code, title, "", 0, 0, "", 0, 0.0, TieredAmortizationClaimStatus.NEW);
    }
}
