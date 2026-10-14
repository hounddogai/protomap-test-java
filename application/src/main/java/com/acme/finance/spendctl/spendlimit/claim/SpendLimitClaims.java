package com.acme.finance.spendctl.spendlimit.claim;

public final class SpendLimitClaims {
    private SpendLimitClaims() {}

    /** Starts a spend limit claim in status draft. */
    public static SpendLimitClaim newSpendLimitClaim(String code, String label) {
        return new SpendLimitClaim(code, label, "", 0, "", 0, 0.0, 0, false, SpendLimitClaimStatus.DRAFT);
    }
}
