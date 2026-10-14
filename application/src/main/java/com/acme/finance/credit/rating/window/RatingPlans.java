package com.acme.finance.credit.rating.window;

public final class RatingPlans {
    private RatingPlans() {}

    /** Starts a rating plan in status proposed. */
    public static RatingPlan newRatingPlan(String code, String label) {
        return new RatingPlan(code, label, "", 0, 0, 0, 0, "", RatingPlanStatus.PROPOSED);
    }
}
