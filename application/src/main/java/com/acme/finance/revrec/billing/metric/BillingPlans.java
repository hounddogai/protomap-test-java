package com.acme.finance.revrec.billing.metric;

public final class BillingPlans {
    private BillingPlans() {}

    /** Starts a billing plan in status requested. */
    public static BillingPlan newBillingPlan(String code, String label) {
        return new BillingPlan(code, label, 0, "", "", 0, 0.0, "", "", BillingPlanStatus.REQUESTED);
    }
}
