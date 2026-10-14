package com.acme.finance.closeops.consolidation.plan;

import java.util.ArrayList;

public final class PendingConsolidationClaims {
    private PendingConsolidationClaims() {}

    /** Starts a pending consolidation claim in status new. */
    public static PendingConsolidationClaim newPendingConsolidationClaim(String code, String name) {
        return new PendingConsolidationClaim(
                code,
                name,
                0.0,
                "",
                "",
                new ArrayList<>(),
                0.0,
                PendingConsolidationClaimStatus.NEW);
    }
}
