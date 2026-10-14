package com.acme.finance.credit.collateral.claim;

public final class CollateralClaims {
    private CollateralClaims() {}

    /** Starts a collateral claim in status idle. */
    public static CollateralClaim newCollateralClaim(String code, String name) {
        return new CollateralClaim(code, name, 0.0, 0, "", 0, "", 0.0, CollateralClaimStatus.IDLE);
    }
}
