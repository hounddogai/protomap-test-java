package com.acme.finance.closeops.elimination.eliminationledger;

public final class EliminationClaims {
    private EliminationClaims() {}

    /** Starts a elimination claim in status new. */
    public static EliminationClaim newEliminationClaim(String code, String title) {
        return new EliminationClaim(code, title, 0, "", 0, EliminationClaimStatus.NEW);
    }
}
