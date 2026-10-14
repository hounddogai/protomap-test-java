package com.acme.finance.regreport.validation.policy;

public final class BatchedValidationThresholds {
    private BatchedValidationThresholds() {}

    /** Starts a batched validation threshold in status draft. */
    public static BatchedValidationThreshold newBatchedValidationThreshold(String code, String title) {
        return new BatchedValidationThreshold(code, title, "", 0.0, 0.0, 0.0, BatchedValidationThresholdStatus.DRAFT);
    }
}
