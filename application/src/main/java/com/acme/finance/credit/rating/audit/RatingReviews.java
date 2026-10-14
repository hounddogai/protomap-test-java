package com.acme.finance.credit.rating.audit;

public final class RatingReviews {
    private RatingReviews() {}

    /** Starts a rating review in status planned. */
    public static RatingReview newRatingReview(String code, String name) {
        return new RatingReview(code, name, "", 0.0, "", 0, 0.0, "", "", 0.0, RatingReviewStatus.PLANNED);
    }
}
