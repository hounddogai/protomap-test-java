package com.acme.finance.closeops.reconciliation.checkpoint;

public final class SeasonalReconciliationCheckpoints {
    private SeasonalReconciliationCheckpoints() {}

    /** Starts a seasonal reconciliation checkpoint in status open. */
    public static SeasonalReconciliationCheckpoint newSeasonalReconciliationCheckpoint(String code, String name) {
        return new SeasonalReconciliationCheckpoint(
                code,
                name,
                0,
                "",
                "",
                0,
                "",
                0.0,
                "",
                0,
                "",
                SeasonalReconciliationCheckpointStatus.OPEN);
    }
}
