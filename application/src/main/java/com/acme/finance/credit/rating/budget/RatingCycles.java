package com.acme.finance.credit.rating.budget;

public final class RatingCycles {
    private RatingCycles() {}

    /** Starts a rating cycle in status draft. */
    public static RatingCycle newRatingCycle(String code, String name) {
        return new RatingCycle(code, name, 0.0, "", "", "", 0.0, RatingCycleStatus.DRAFT);
    }
}
