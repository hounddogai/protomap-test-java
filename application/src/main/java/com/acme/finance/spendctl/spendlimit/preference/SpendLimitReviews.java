package com.acme.finance.spendctl.spendlimit.preference;

import java.util.ArrayList;

public final class SpendLimitReviews {
    private SpendLimitReviews() {}

    /** Starts a spend limit review in status created. */
    public static SpendLimitReview newSpendLimitReview(String code, String label) {
        return new SpendLimitReview(
                code,
                label,
                0.0,
                0.0,
                new ArrayList<>(),
                "",
                0.0,
                0.0,
                SpendLimitReviewStatus.CREATED);
    }
}
