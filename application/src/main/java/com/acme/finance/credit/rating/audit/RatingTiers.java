package com.acme.finance.credit.rating.audit;

import java.util.ArrayList;

public final class RatingTiers {
    private RatingTiers() {}

    /** Starts a rating tier in status created. */
    public static RatingTier newRatingTier(String code, String name) {
        return new RatingTier(code, name, 0.0, false, new ArrayList<>(), 0.0, 0, 0, RatingTierStatus.CREATED);
    }
}
