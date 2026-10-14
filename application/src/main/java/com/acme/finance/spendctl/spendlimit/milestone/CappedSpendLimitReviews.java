package com.acme.finance.spendctl.spendlimit.milestone;

public final class CappedSpendLimitReviews {
    private CappedSpendLimitReviews() {}

    /** Starts a capped spend limit review in status open. */
    public static CappedSpendLimitReview newCappedSpendLimitReview(String code, String label) {
        return new CappedSpendLimitReview(
                code,
                label,
                0.0,
                "",
                0,
                0.0,
                "",
                0.0,
                0,
                "",
                CappedSpendLimitReviewStatus.OPEN);
    }
}
