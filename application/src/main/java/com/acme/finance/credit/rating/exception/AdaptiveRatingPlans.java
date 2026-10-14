package com.acme.finance.credit.rating.exception;

public final class AdaptiveRatingPlans {
    private AdaptiveRatingPlans() {}

    /** Starts a adaptive rating plan in status open. */
    public static AdaptiveRatingPlan newAdaptiveRatingPlan(String code, String title) {
        return new AdaptiveRatingPlan(code, title, "", 0, 0, "", "", 0.0, 0.0, "", 0.0, AdaptiveRatingPlanStatus.OPEN);
    }
}
