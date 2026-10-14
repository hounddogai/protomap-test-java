package com.acme.finance.revrec.schedule.schedulebatch;

public final class FallbackScheduleBatches {
    private FallbackScheduleBatches() {}

    /** Starts a fallback schedule batch in status proposed. */
    public static FallbackScheduleBatch newFallbackScheduleBatch(String code, String title) {
        return new FallbackScheduleBatch(code, title, 0, 0, "", 0.0, FallbackScheduleBatchStatus.PROPOSED);
    }
}
