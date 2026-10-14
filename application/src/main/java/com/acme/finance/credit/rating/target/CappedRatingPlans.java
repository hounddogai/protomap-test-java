package com.acme.finance.credit.rating.target;

public final class CappedRatingPlans {
    private CappedRatingPlans() {}

    /** Starts a capped rating plan in status idle. */
    public static CappedRatingPlan newCappedRatingPlan(String code, String label) {
        return new CappedRatingPlan(code, label, "", 0, "", 0.0, CappedRatingPlanStatus.IDLE);
    }
}
