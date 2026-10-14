package com.acme.finance.credit.rating.threshold;

public final class RatingWindows {
    private RatingWindows() {}

    /** Starts a rating window in status idle. */
    public static RatingWindow newRatingWindow(String code, String label) {
        return new RatingWindow(code, label, "", 0.0, "", RatingWindowStatus.IDLE);
    }
}
