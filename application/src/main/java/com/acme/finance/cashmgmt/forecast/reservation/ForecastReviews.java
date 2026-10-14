package com.acme.finance.cashmgmt.forecast.reservation;

public final class ForecastReviews {
    private ForecastReviews() {}

    /** Starts a forecast review in status proposed. */
    public static ForecastReview newForecastReview(String code, String label) {
        return new ForecastReview(code, label, 0, false, "", 0, "", "", "", ForecastReviewStatus.PROPOSED);
    }
}
