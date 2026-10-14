package com.acme.finance.credit.rating.threshold;

public final class RatingThresholds {
    private RatingThresholds() {}

    /** Starts a rating threshold in status proposed. */
    public static RatingThreshold newRatingThreshold(String code, String name) {
        return new RatingThreshold(code, name, 0, 0.0, false, "", 0.0, RatingThresholdStatus.PROPOSED);
    }
}
