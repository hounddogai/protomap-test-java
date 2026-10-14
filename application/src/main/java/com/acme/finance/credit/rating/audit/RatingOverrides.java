package com.acme.finance.credit.rating.audit;

import java.util.ArrayList;

public final class RatingOverrides {
    private RatingOverrides() {}

    /** Starts a rating override in status created. */
    public static RatingOverride newRatingOverride(String code, String name) {
        return new RatingOverride(
                code,
                name,
                "",
                false,
                "",
                0,
                new ArrayList<>(),
                0.0,
                0,
                "",
                RatingOverrideStatus.CREATED);
    }
}
