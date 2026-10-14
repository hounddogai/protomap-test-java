package com.acme.finance.credit.rating.ratingwindow;

public final class RatingDigests {
    private RatingDigests() {}

    /** Starts a rating digest in status idle. */
    public static RatingDigest newRatingDigest(String code, String title) {
        return new RatingDigest(code, title, "", 0.0, false, "", "", "", "", 0, 0, RatingDigestStatus.IDLE);
    }
}
