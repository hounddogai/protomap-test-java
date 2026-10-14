package com.acme.finance.investor.capitalcall.window;

public final class CapitalCallReviews {
    private CapitalCallReviews() {}

    /** Starts a capital call review in status requested. */
    public static CapitalCallReview newCapitalCallReview(String code, String title) {
        return new CapitalCallReview(code, title, "", 0, 0, 0, "", "", 0.0, 0, CapitalCallReviewStatus.REQUESTED);
    }
}
