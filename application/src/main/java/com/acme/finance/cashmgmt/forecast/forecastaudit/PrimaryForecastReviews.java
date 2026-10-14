package com.acme.finance.cashmgmt.forecast.forecastaudit;

public final class PrimaryForecastReviews {
    private PrimaryForecastReviews() {}

    /** Starts a primary forecast review in status idle. */
    public static PrimaryForecastReview newPrimaryForecastReview(String code, String title) {
        return new PrimaryForecastReview(code, title, 0, 0, false, false, "", 0.0, PrimaryForecastReviewStatus.IDLE);
    }
}
