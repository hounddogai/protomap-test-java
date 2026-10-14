package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;

public final class BatchedValidationReviews {
    private BatchedValidationReviews() {}

    /** Starts a batched validation review in status draft. */
    public static BatchedValidationReview newBatchedValidationReview(String code, String label) {
        return new BatchedValidationReview(
                code,
                label,
                new ArrayList<>(),
                0.0,
                "",
                BatchedValidationReviewStatus.DRAFT);
    }
}
