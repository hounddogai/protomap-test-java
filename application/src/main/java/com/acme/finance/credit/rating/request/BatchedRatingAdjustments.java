package com.acme.finance.credit.rating.request;

public final class BatchedRatingAdjustments {
    private BatchedRatingAdjustments() {}

    /** Starts a batched rating adjustment in status created. */
    public static BatchedRatingAdjustment newBatchedRatingAdjustment(String code, String name) {
        return new BatchedRatingAdjustment(
                code,
                name,
                0,
                0.0,
                "",
                0.0,
                0.0,
                0,
                false,
                BatchedRatingAdjustmentStatus.CREATED);
    }
}
