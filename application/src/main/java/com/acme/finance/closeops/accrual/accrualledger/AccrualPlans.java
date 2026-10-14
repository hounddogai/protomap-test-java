package com.acme.finance.closeops.accrual.accrualledger;

import java.util.HashMap;

public final class AccrualPlans {
    private AccrualPlans() {}

    /** Starts a accrual plan in status open. */
    public static AccrualPlan newAccrualPlan(String code, String name) {
        return new AccrualPlan(code, name, 0.0, "", new HashMap<>(), "", AccrualPlanStatus.OPEN);
    }
}
