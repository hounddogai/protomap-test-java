package com.acme.finance.credit.rating.ratingwindow;

public final class ManualRatingWindows {
    private ManualRatingWindows() {}

    /** Starts a manual rating window in status draft. */
    public static ManualRatingWindow newManualRatingWindow(String code, String label) {
        return new ManualRatingWindow(code, label, "", 0, 0.0, false, ManualRatingWindowStatus.DRAFT);
    }
}
