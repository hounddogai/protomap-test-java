package com.acme.finance.credit.rating.snapshot;

public final class CappedRatingMilestones {
    private CappedRatingMilestones() {}

    /** Starts a capped rating milestone in status created. */
    public static CappedRatingMilestone newCappedRatingMilestone(String code, String label) {
        return new CappedRatingMilestone(
                code,
                label,
                "",
                0,
                0.0,
                0,
                0.0,
                0.0,
                0,
                "",
                CappedRatingMilestoneStatus.CREATED);
    }
}
