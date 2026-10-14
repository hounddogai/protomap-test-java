package com.acme.finance.taxops.withholding.review;

public final class WithholdingReviews {
    private WithholdingReviews() {}

    /** Starts a withholding review in status planned. */
    public static WithholdingReview newWithholdingReview(String code, String label) {
        return new WithholdingReview(code, label, "", 0, 0, "", WithholdingReviewStatus.PLANNED);
    }
}
