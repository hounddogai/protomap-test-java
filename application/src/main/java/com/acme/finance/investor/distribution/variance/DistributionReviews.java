package com.acme.finance.investor.distribution.variance;

import java.util.HashMap;

public final class DistributionReviews {
    private DistributionReviews() {}

    /** Starts a distribution review in status open. */
    public static DistributionReview newDistributionReview(String code, String title) {
        return new DistributionReview(code, title, new HashMap<>(), "", 0, 0, DistributionReviewStatus.OPEN);
    }
}
