package com.acme.finance.regreport.validation.template;

public final class BatchedValidationCheckpoints {
    private BatchedValidationCheckpoints() {}

    /** Starts a batched validation checkpoint in status new. */
    public static BatchedValidationCheckpoint newBatchedValidationCheckpoint(String code, String title) {
        return new BatchedValidationCheckpoint(
                code,
                title,
                "",
                0.0,
                false,
                "",
                0,
                "",
                0,
                0,
                BatchedValidationCheckpointStatus.NEW);
    }
}
