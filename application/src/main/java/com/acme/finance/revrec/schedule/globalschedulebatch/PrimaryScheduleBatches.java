package com.acme.finance.revrec.schedule.globalschedulebatch;

public final class PrimaryScheduleBatches {
    private PrimaryScheduleBatches() {}

    /** Starts a primary schedule batch in status draft. */
    public static PrimaryScheduleBatch newPrimaryScheduleBatch(String code, String title) {
        return new PrimaryScheduleBatch(code, title, "", 0, 0.0, "", PrimaryScheduleBatchStatus.DRAFT);
    }
}
