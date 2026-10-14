package com.acme.finance.closeops.consolidation.rule;

public final class FallbackConsolidationTargets {
    private FallbackConsolidationTargets() {}

    /** Starts a fallback consolidation target in status requested. */
    public static FallbackConsolidationTarget newFallbackConsolidationTarget(String code, String title) {
        return new FallbackConsolidationTarget(
                code,
                title,
                0,
                0,
                false,
                "",
                0.0,
                0.0,
                0,
                FallbackConsolidationTargetStatus.REQUESTED);
    }
}
