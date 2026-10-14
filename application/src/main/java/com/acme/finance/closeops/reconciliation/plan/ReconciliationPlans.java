package com.acme.finance.closeops.reconciliation.plan;

public final class ReconciliationPlans {
    private ReconciliationPlans() {}

    /** Starts a reconciliation plan in status idle. */
    public static ReconciliationPlan newReconciliationPlan(String code, String name) {
        return new ReconciliationPlan(
                code,
                name,
                false,
                "",
                0.0,
                "",
                0.0,
                "",
                0,
                false,
                0,
                ReconciliationPlanStatus.IDLE);
    }
}
