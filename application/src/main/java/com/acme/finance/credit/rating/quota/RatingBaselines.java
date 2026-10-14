package com.acme.finance.credit.rating.quota;

public final class RatingBaselines {
    private RatingBaselines() {}

    /** Starts a rating baseline in status proposed. */
    public static RatingBaseline newRatingBaseline(String code, String name) {
        return new RatingBaseline(code, name, 0.0, 0, "", "", "", "", RatingBaselineStatus.PROPOSED);
    }
}
