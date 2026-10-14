package com.acme.finance.taxops.withholding.schedule;

public final class BatchedWithholdingThresholds {
    private BatchedWithholdingThresholds() {}

    /** Starts a batched withholding threshold in status draft. */
    public static BatchedWithholdingThreshold newBatchedWithholdingThreshold(String code, String title) {
        return new BatchedWithholdingThreshold(code, title, 0, 0, 0, "", 0.0, BatchedWithholdingThresholdStatus.DRAFT);
    }
}
