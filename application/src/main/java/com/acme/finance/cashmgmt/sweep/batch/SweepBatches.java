package com.acme.finance.cashmgmt.sweep.batch;

public final class SweepBatches {
    private SweepBatches() {}

    /** Starts a sweep batch in status planned. */
    public static SweepBatch newSweepBatch(String code, String name) {
        return new SweepBatch(code, name, 0, 0.0, 0.0, "", 0, 0, 0.0, false, SweepBatchStatus.PLANNED);
    }
}
