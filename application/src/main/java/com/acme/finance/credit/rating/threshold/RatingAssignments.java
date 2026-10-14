package com.acme.finance.credit.rating.threshold;

public final class RatingAssignments {
    private RatingAssignments() {}

    /** Starts a rating assignment in status idle. */
    public static RatingAssignment newRatingAssignment(String code, String title) {
        return new RatingAssignment(code, title, 0, false, 0, 0.0, 0.0, "", 0.0, RatingAssignmentStatus.IDLE);
    }
}
