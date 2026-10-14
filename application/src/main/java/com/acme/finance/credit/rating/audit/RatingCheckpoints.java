package com.acme.finance.credit.rating.audit;

public final class RatingCheckpoints {
    private RatingCheckpoints() {}

    /** Starts a rating checkpoint in status proposed. */
    public static RatingCheckpoint newRatingCheckpoint(String code, String name) {
        return new RatingCheckpoint(code, name, false, 0, 0.0, 0.0, RatingCheckpointStatus.PROPOSED);
    }
}
