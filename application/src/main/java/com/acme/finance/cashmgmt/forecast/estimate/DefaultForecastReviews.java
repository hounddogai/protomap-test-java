package com.acme.finance.cashmgmt.forecast.estimate;

public final class DefaultForecastReviews {
    private DefaultForecastReviews() {}

    /** Starts a default forecast review in status created. */
    public static DefaultForecastReview newDefaultForecastReview(String code, String title) {
        return new DefaultForecastReview(
                code,
                title,
                "",
                0.0,
                0,
                0,
                0.0,
                0,
                0,
                "",
                0,
                DefaultForecastReviewStatus.CREATED);
    }
}
