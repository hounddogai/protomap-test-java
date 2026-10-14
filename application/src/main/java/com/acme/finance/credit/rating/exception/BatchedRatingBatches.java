package com.acme.finance.credit.rating.exception;

public final class BatchedRatingBatches {
    private BatchedRatingBatches() {}

    /** Starts a batched rating batch in status requested. */
    public static BatchedRatingBatch newBatchedRatingBatch(String code, String name) {
        return new BatchedRatingBatch(code, name, "", 0, "", 0.0, "", 0.0, "", BatchedRatingBatchStatus.REQUESTED);
    }
}
