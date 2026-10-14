package com.acme.finance.credit.covenant.claim;

public final class CovenantClaims {
    private CovenantClaims() {}

    /** Starts a covenant claim in status new. */
    public static CovenantClaim newCovenantClaim(String code, String label) {
        return new CovenantClaim(code, label, 0.0, 0.0, 0, "", 0.0, 0, 0, CovenantClaimStatus.NEW);
    }
}
