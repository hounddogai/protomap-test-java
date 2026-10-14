package com.acme.finance.credit.rating.target;

public final class RatingTargets {
    private RatingTargets() {}

    /** Starts a rating target in status idle. */
    public static RatingTarget newRatingTarget(String code, String label) {
        return new RatingTarget(code, label, 0.0, 0, "", RatingTargetStatus.IDLE);
    }
}
