package com.acme.finance.closeops.elimination.ledger;

public final class EliminationBatches {
    private EliminationBatches() {}

    /** Starts a elimination batch in status requested. */
    public static EliminationBatch newEliminationBatch(String code, String title) {
        return new EliminationBatch(
                code,
                title,
                0.0,
                0,
                0,
                "",
                "",
                false,
                0.0,
                false,
                "",
                EliminationBatchStatus.REQUESTED);
    }
}
