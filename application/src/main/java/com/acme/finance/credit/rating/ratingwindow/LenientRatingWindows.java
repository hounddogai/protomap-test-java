package com.acme.finance.credit.rating.ratingwindow;

public final class LenientRatingWindows {
    private LenientRatingWindows() {}

    /** Starts a lenient rating window in status new. */
    public static LenientRatingWindow newLenientRatingWindow(String code, String label) {
        return new LenientRatingWindow(code, label, 0.0, "", 0, 0.0, 0, LenientRatingWindowStatus.NEW);
    }
}
