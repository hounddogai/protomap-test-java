package com.acme.finance.credit.covenant.notice;

public final class TieredCovenantClaims {
    private TieredCovenantClaims() {}

    /** Starts a tiered covenant claim in status draft. */
    public static TieredCovenantClaim newTieredCovenantClaim(String code, String label) {
        return new TieredCovenantClaim(
                code,
                label,
                0.0,
                "",
                0.0,
                "",
                "",
                0,
                false,
                "",
                TieredCovenantClaimStatus.DRAFT);
    }
}
