package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;

public final class PrimaryRatingPlans {
    private PrimaryRatingPlans() {}

    /** Starts a primary rating plan in status idle. */
    public static PrimaryRatingPlan newPrimaryRatingPlan(String code, String label) {
        return new PrimaryRatingPlan(
                code,
                label,
                0,
                0.0,
                0.0,
                "",
                new ArrayList<>(),
                "",
                "",
                "",
                PrimaryRatingPlanStatus.IDLE);
    }
}
