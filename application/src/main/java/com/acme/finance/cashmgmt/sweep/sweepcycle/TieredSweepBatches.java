package com.acme.finance.cashmgmt.sweep.sweepcycle;

public final class TieredSweepBatches {
    private TieredSweepBatches() {}

    /** Starts a tiered sweep batch in status open. */
    public static TieredSweepBatch newTieredSweepBatch(String code, String name) {
        return new TieredSweepBatch(code, name, "", "", 0.0, "", TieredSweepBatchStatus.OPEN);
    }
}
