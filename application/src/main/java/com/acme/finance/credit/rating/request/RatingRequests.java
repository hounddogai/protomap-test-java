package com.acme.finance.credit.rating.request;

public final class RatingRequests {
    private RatingRequests() {}

    /** Starts a rating request in status created. */
    public static RatingRequest newRatingRequest(String code, String label) {
        return new RatingRequest(code, label, "", false, 0.0, RatingRequestStatus.CREATED);
    }
}
