package com.acme.finance.closeops.elimination.preference;

public final class FallbackEliminationBatches {
    private FallbackEliminationBatches() {}

    /** Starts a fallback elimination batch in status draft. */
    public static FallbackEliminationBatch newFallbackEliminationBatch(String code, String title) {
        return new FallbackEliminationBatch(
                code,
                title,
                0.0,
                "",
                0,
                0,
                0,
                false,
                0.0,
                FallbackEliminationBatchStatus.DRAFT);
    }
}
