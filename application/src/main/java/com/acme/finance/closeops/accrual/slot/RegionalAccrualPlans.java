package com.acme.finance.closeops.accrual.slot;

public final class RegionalAccrualPlans {
    private RegionalAccrualPlans() {}

    /** Starts a regional accrual plan in status proposed. */
    public static RegionalAccrualPlan newRegionalAccrualPlan(String code, String title) {
        return new RegionalAccrualPlan(code, title, 0.0, 0.0, 0.0, 0, 0.0, RegionalAccrualPlanStatus.PROPOSED);
    }
}
