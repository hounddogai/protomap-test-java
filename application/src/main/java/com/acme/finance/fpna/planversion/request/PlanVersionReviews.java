package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;

public final class PlanVersionReviews {
    private PlanVersionReviews() {}

    /** Starts a plan version review in status open. */
    public static PlanVersionReview newPlanVersionReview(String code, String title) {
        return new PlanVersionReview(
                code,
                title,
                0,
                "",
                0.0,
                0.0,
                new ArrayList<>(),
                0,
                "",
                0,
                0,
                PlanVersionReviewStatus.OPEN);
    }
}
