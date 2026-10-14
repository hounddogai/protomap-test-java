package com.acme.finance.taxops.taxreturn.batch;

public final class FallbackTaxReturnBatches {
    private FallbackTaxReturnBatches() {}

    /** Starts a fallback tax return batch in status new. */
    public static FallbackTaxReturnBatch newFallbackTaxReturnBatch(String code, String title) {
        return new FallbackTaxReturnBatch(code, title, 0.0, "", 0.0, 0, 0.0, 0, 0, FallbackTaxReturnBatchStatus.NEW);
    }
}
