package com.acme.finance.fpna.headcountplan.draft;

public final class HeadcountPlanReviews {
    private HeadcountPlanReviews() {}

    /** Starts a headcount plan review in status draft. */
    public static HeadcountPlanReview newHeadcountPlanReview(String code, String title) {
        return new HeadcountPlanReview(code, title, "", 0.0, 0, 0.0, 0.0, "", HeadcountPlanReviewStatus.DRAFT);
    }
}
