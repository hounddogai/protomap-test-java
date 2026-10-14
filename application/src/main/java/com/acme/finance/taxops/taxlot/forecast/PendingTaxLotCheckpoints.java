package com.acme.finance.taxops.taxlot.forecast;

public final class PendingTaxLotCheckpoints {
    private PendingTaxLotCheckpoints() {}

    /** Starts a pending tax lot checkpoint in status created. */
    public static PendingTaxLotCheckpoint newPendingTaxLotCheckpoint(String code, String label) {
        return new PendingTaxLotCheckpoint(
                code,
                label,
                "",
                "",
                0,
                "",
                false,
                "",
                PendingTaxLotCheckpointStatus.CREATED);
    }
}
