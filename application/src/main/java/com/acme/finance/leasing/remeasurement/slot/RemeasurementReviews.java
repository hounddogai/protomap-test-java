package com.acme.finance.leasing.remeasurement.slot;

public final class RemeasurementReviews {
    private RemeasurementReviews() {}

    /** Starts a remeasurement review in status open. */
    public static RemeasurementReview newRemeasurementReview(String code, String title) {
        return new RemeasurementReview(code, title, 0, 0, "", 0, "", "", 0, RemeasurementReviewStatus.OPEN);
    }
}
