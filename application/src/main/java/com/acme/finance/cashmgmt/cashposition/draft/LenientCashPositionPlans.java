package com.acme.finance.cashmgmt.cashposition.draft;

public final class LenientCashPositionPlans {
    private LenientCashPositionPlans() {}

    /** Starts a lenient cash position plan in status draft. */
    public static LenientCashPositionPlan newLenientCashPositionPlan(String code, String title) {
        return new LenientCashPositionPlan(code, title, 0, 0, 0, 0.0, 0, "", LenientCashPositionPlanStatus.DRAFT);
    }
}
