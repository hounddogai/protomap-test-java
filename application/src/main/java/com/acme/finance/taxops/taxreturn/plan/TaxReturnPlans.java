package com.acme.finance.taxops.taxreturn.plan;

public final class TaxReturnPlans {
    private TaxReturnPlans() {}

    /** Starts a tax return plan in status requested. */
    public static TaxReturnPlan newTaxReturnPlan(String code, String title) {
        return new TaxReturnPlan(code, title, 0.0, "", 0, TaxReturnPlanStatus.REQUESTED);
    }
}
