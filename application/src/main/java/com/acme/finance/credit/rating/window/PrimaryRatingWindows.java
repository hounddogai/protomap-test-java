package com.acme.finance.credit.rating.window;

public final class PrimaryRatingWindows {
    private PrimaryRatingWindows() {}

    /** Starts a primary rating window in status new. */
    public static PrimaryRatingWindow newPrimaryRatingWindow(String code, String name) {
        return new PrimaryRatingWindow(code, name, "", "", "", "", 0, PrimaryRatingWindowStatus.NEW);
    }
}
