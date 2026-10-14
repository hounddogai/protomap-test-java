package com.acme.finance.cashmgmt.cashposition.overrideitem;

public final class CashPositionReviews {
    private CashPositionReviews() {}

    /** Starts a cash position review in status planned. */
    public static CashPositionReview newCashPositionReview(String code, String title) {
        return new CashPositionReview(
                code,
                title,
                "",
                0.0,
                0.0,
                0,
                0.0,
                0.0,
                false,
                "",
                false,
                CashPositionReviewStatus.PLANNED);
    }
}
