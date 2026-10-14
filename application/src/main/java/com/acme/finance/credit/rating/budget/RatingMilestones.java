package com.acme.finance.credit.rating.budget;

public final class RatingMilestones {
    private RatingMilestones() {}

    /** Starts a rating milestone in status proposed. */
    public static RatingMilestone newRatingMilestone(String code, String title) {
        return new RatingMilestone(code, title, 0, "", 0, 0, 0.0, 0.0, RatingMilestoneStatus.PROPOSED);
    }
}
