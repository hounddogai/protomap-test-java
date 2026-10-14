package com.acme.finance.credit.rating.rule;

public final class RatingMappings {
    private RatingMappings() {}

    /** Starts a rating mapping in status draft. */
    public static RatingMapping newRatingMapping(String code, String title) {
        return new RatingMapping(code, title, "", "", "", "", "", false, 0, "", 0, RatingMappingStatus.DRAFT);
    }
}
