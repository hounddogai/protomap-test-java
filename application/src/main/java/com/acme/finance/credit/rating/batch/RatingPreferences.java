package com.acme.finance.credit.rating.batch;

public final class RatingPreferences {
    private RatingPreferences() {}

    /** Starts a rating preference in status new. */
    public static RatingPreference newRatingPreference(String code, String title) {
        return new RatingPreference(code, title, 0, 0, 0.0, RatingPreferenceStatus.NEW);
    }
}
