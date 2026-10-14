package com.acme.finance.credit.rating.request;

public final class FallbackRatingBaselines {
    private FallbackRatingBaselines() {}

    /** Starts a fallback rating baseline in status new. */
    public static FallbackRatingBaseline newFallbackRatingBaseline(String code, String name) {
        return new FallbackRatingBaseline(code, name, 0.0, false, "", 0, "", FallbackRatingBaselineStatus.NEW);
    }
}
