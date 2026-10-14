package com.acme.finance.closeops.consolidation.snapshot;

public final class ScheduledConsolidationClaims {
    private ScheduledConsolidationClaims() {}

    /** Starts a scheduled consolidation claim in status idle. */
    public static ScheduledConsolidationClaim newScheduledConsolidationClaim(String code, String name) {
        return new ScheduledConsolidationClaim(
                code,
                name,
                0,
                0,
                0.0,
                "",
                0,
                "",
                "",
                "",
                "",
                ScheduledConsolidationClaimStatus.IDLE);
    }
}
