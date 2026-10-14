package com.acme.finance.taxops.taxreturn.assignment;

public final class CappedTaxReturnBatches {
    private CappedTaxReturnBatches() {}

    /** Starts a capped tax return batch in status draft. */
    public static CappedTaxReturnBatch newCappedTaxReturnBatch(String code, String label) {
        return new CappedTaxReturnBatch(code, label, 0.0, "", 0.0, 0, "", CappedTaxReturnBatchStatus.DRAFT);
    }
}
