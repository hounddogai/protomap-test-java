package com.acme.finance.fpna.headcountplan.draft;

public final class BatchedHeadcountPlanReviews {
    private BatchedHeadcountPlanReviews() {}

    /** Starts a batched headcount plan review in status proposed. */
    public static BatchedHeadcountPlanReview newBatchedHeadcountPlanReview(String code, String title) {
        return new BatchedHeadcountPlanReview(
                code,
                title,
                0.0,
                0,
                "",
                0,
                0.0,
                BatchedHeadcountPlanReviewStatus.PROPOSED);
    }
}
