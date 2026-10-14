package com.acme.finance.closeops.consolidation.agreement;

public final class GlobalConsolidationClaims {
    private GlobalConsolidationClaims() {}

    /** Starts a global consolidation claim in status created. */
    public static GlobalConsolidationClaim newGlobalConsolidationClaim(String code, String name) {
        return new GlobalConsolidationClaim(
                code,
                name,
                0.0,
                "",
                "",
                "",
                "",
                0.0,
                0.0,
                "",
                GlobalConsolidationClaimStatus.CREATED);
    }
}
