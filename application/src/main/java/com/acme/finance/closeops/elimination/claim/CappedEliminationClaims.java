package com.acme.finance.closeops.elimination.claim;

public final class CappedEliminationClaims {
    private CappedEliminationClaims() {}

    /** Starts a capped elimination claim in status open. */
    public static CappedEliminationClaim newCappedEliminationClaim(String code, String title) {
        return new CappedEliminationClaim(code, title, false, "", 0, "", "", "", CappedEliminationClaimStatus.OPEN);
    }
}
