package com.acme.finance.taxops.withholding.claim;

public final class WithholdingClaims {
    private WithholdingClaims() {}

    /** Starts a withholding claim in status draft. */
    public static WithholdingClaim newWithholdingClaim(String code, String title) {
        return new WithholdingClaim(code, title, "", "", 0.0, false, WithholdingClaimStatus.DRAFT);
    }
}
