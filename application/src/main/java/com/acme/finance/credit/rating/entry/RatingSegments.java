package com.acme.finance.credit.rating.entry;

public final class RatingSegments {
    private RatingSegments() {}

    /** Starts a rating segment in status created. */
    public static RatingSegment newRatingSegment(String code, String name) {
        return new RatingSegment(code, name, 0.0, "", "", 0.0, 0, "", 0.0, "", 0.0, RatingSegmentStatus.CREATED);
    }
}
