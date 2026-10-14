package com.acme.finance.taxops.taxlot.checkpoint;

public final class TaxLotCheckpoints {
    private TaxLotCheckpoints() {}

    /** Starts a tax lot checkpoint in status open. */
    public static TaxLotCheckpoint newTaxLotCheckpoint(String code, String title) {
        return new TaxLotCheckpoint(code, title, 0.0, "", 0, 0.0, TaxLotCheckpointStatus.OPEN);
    }
}
