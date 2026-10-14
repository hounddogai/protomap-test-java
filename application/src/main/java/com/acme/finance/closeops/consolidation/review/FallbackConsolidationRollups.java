package com.acme.finance.closeops.consolidation.review;

public final class FallbackConsolidationRollups {
    private FallbackConsolidationRollups() {}

    /** Starts a fallback consolidation rollup in status open. */
    public static FallbackConsolidationRollup newFallbackConsolidationRollup(String code, String title) {
        return new FallbackConsolidationRollup(
                code,
                title,
                "",
                false,
                0.0,
                0.0,
                "",
                0,
                "",
                0,
                "",
                FallbackConsolidationRollupStatus.OPEN);
    }
}
