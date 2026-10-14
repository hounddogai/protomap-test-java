package com.acme.finance.revrec.schedule.batch;

public final class ScheduleBatches {
    private ScheduleBatches() {}

    /** Starts a schedule batch in status requested. */
    public static ScheduleBatch newScheduleBatch(String code, String label) {
        return new ScheduleBatch(code, label, "", false, 0.0, ScheduleBatchStatus.REQUESTED);
    }
}
