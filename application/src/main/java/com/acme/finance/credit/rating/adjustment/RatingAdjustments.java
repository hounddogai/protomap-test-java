package com.acme.finance.credit.rating.adjustment;

public final class RatingAdjustments {
    private RatingAdjustments() {}

    /** Starts a rating adjustment in status proposed. */
    public static RatingAdjustment newRatingAdjustment(String code, String name) {
        return new RatingAdjustment(code, name, "", 0.0, 0, 0.0, 0, "", "", RatingAdjustmentStatus.PROPOSED);
    }
}
