package com.acme.finance.closeops.consolidation.segment;

public final class ConsolidationClaims {
    private ConsolidationClaims() {}

    /** Starts a consolidation claim in status draft. */
    public static ConsolidationClaim newConsolidationClaim(String code, String title) {
        return new ConsolidationClaim(code, title, 0.0, 0, 0, "", "", "", 0, 0, "", ConsolidationClaimStatus.DRAFT);
    }
}
