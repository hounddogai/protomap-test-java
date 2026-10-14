package com.acme.finance.credit.rating.rule;

public final class RatingBundles {
    private RatingBundles() {}

    /** Starts a rating bundle in status created. */
    public static RatingBundle newRatingBundle(String code, String name) {
        return new RatingBundle(code, name, false, 0, "", 0, 0.0, 0.0, 0.0, 0, 0, RatingBundleStatus.CREATED);
    }
}
