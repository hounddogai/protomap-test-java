package com.acme.finance.fpna.variance.variancebundle;

public final class RegionalVarianceReviews {
    private RegionalVarianceReviews() {}

    /** Starts a regional variance review in status planned. */
    public static RegionalVarianceReview newRegionalVarianceReview(String code, String name) {
        return new RegionalVarianceReview(
                code,
                name,
                false,
                "",
                0,
                "",
                false,
                "",
                0,
                RegionalVarianceReviewStatus.PLANNED);
    }
}
