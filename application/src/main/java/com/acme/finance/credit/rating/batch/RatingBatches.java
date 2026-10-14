package com.acme.finance.credit.rating.batch;

public final class RatingBatches {
    private RatingBatches() {}

    /** Starts a rating batch in status new. */
    public static RatingBatch newRatingBatch(String code, String label) {
        return new RatingBatch(code, label, "", 0.0, 0.0, "", 0.0, "", 0.0, 0, "", RatingBatchStatus.NEW);
    }
}
