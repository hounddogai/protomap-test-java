package com.acme.finance.spendctl.spendlimit.limitrule;

public final class RollingSpendLimitReviews {
    private RollingSpendLimitReviews() {}

    /** Starts a rolling spend limit review in status planned. */
    public static RollingSpendLimitReview newRollingSpendLimitReview(String code, String label) {
        return new RollingSpendLimitReview(
                code,
                label,
                0,
                0,
                0,
                0,
                0,
                0.0,
                0,
                false,
                "",
                RollingSpendLimitReviewStatus.PLANNED);
    }
}
