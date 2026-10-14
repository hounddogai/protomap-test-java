package com.acme.finance.credit.rating.batch;

public final class RatingProfiles {
    private RatingProfiles() {}

    /** Starts a rating profile in status requested. */
    public static RatingProfile newRatingProfile(String code, String title) {
        return new RatingProfile(code, title, "", false, 0.0, "", 0.0, 0, 0.0, RatingProfileStatus.REQUESTED);
    }
}
