package com.acme.finance.cashmgmt.cashposition.checkpoint;

public final class CashPositionPlans {
    private CashPositionPlans() {}

    /** Starts a cash position plan in status open. */
    public static CashPositionPlan newCashPositionPlan(String code, String title) {
        return new CashPositionPlan(code, title, "", 0.0, 0, "", "", 0.0, false, CashPositionPlanStatus.OPEN);
    }
}
