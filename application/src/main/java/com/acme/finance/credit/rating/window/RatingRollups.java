package com.acme.finance.credit.rating.window;

public final class RatingRollups {
    private RatingRollups() {}

    /** Starts a rating rollup in status created. */
    public static RatingRollup newRatingRollup(String code, String title) {
        return new RatingRollup(code, title, "", 0.0, "", 0.0, false, "", "", 0.0, RatingRollupStatus.CREATED);
    }
}
