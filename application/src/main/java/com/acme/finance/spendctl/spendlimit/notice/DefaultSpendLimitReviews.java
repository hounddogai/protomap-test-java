package com.acme.finance.spendctl.spendlimit.notice;

public final class DefaultSpendLimitReviews {
    private DefaultSpendLimitReviews() {}

    /** Starts a default spend limit review in status planned. */
    public static DefaultSpendLimitReview newDefaultSpendLimitReview(String code, String name) {
        return new DefaultSpendLimitReview(code, name, "", 0.0, 0, "", 0, 0, DefaultSpendLimitReviewStatus.PLANNED);
    }
}
