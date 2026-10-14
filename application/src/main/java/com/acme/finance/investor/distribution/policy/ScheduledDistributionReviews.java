package com.acme.finance.investor.distribution.policy;

public final class ScheduledDistributionReviews {
    private ScheduledDistributionReviews() {}

    /** Starts a scheduled distribution review in status open. */
    public static ScheduledDistributionReview newScheduledDistributionReview(String code, String name) {
        return new ScheduledDistributionReview(
                code,
                name,
                "",
                0,
                0.0,
                0,
                0.0,
                0,
                "",
                ScheduledDistributionReviewStatus.OPEN);
    }
}
