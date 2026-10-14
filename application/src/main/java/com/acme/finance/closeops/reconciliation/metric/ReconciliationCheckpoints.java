package com.acme.finance.closeops.reconciliation.metric;

public final class ReconciliationCheckpoints {
    private ReconciliationCheckpoints() {}

    /** Starts a reconciliation checkpoint in status new. */
    public static ReconciliationCheckpoint newReconciliationCheckpoint(String code, String name) {
        return new ReconciliationCheckpoint(
                code,
                name,
                "",
                "",
                false,
                0.0,
                "",
                0.0,
                "",
                0.0,
                "",
                ReconciliationCheckpointStatus.NEW);
    }
}
