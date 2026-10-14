package com.acme.finance.fpna.variance.variancedraft;

public final class VarianceReviews {
    private VarianceReviews() {}

    /** Starts a variance review in status planned. */
    public static VarianceReview newVarianceReview(String code, String name) {
        return new VarianceReview(code, name, 0, "", "", 0, VarianceReviewStatus.PLANNED);
    }
}
