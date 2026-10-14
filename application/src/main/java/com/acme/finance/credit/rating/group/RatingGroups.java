package com.acme.finance.credit.rating.group;

public final class RatingGroups {
    private RatingGroups() {}

    /** Starts a rating group in status created. */
    public static RatingGroup newRatingGroup(String code, String title) {
        return new RatingGroup(code, title, "", "", 0, 0.0, 0.0, "", 0, RatingGroupStatus.CREATED);
    }
}
