package com.acme.finance.credit.rating.snapshot;

public final class RatingSnapshots {
    private RatingSnapshots() {}

    /** Starts a rating snapshot in status open. */
    public static RatingSnapshot newRatingSnapshot(String code, String name) {
        return new RatingSnapshot(code, name, "", 0, 0.0, "", 0.0, RatingSnapshotStatus.OPEN);
    }
}
