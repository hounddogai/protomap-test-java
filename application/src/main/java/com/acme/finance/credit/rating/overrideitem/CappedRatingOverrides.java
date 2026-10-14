package com.acme.finance.credit.rating.overrideitem;

public final class CappedRatingOverrides {
    private CappedRatingOverrides() {}

    /** Starts a capped rating override in status new. */
    public static CappedRatingOverride newCappedRatingOverride(String code, String label) {
        return new CappedRatingOverride(code, label, 0.0, 0, 0.0, CappedRatingOverrideStatus.NEW);
    }
}
