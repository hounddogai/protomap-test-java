package com.acme.finance.taxops.taxlot.plan;

public final class TaxLotPlans {
    private TaxLotPlans() {}

    /** Starts a tax lot plan in status requested. */
    public static TaxLotPlan newTaxLotPlan(String code, String label) {
        return new TaxLotPlan(code, label, "", false, 0, 0, "", false, 0.0, TaxLotPlanStatus.REQUESTED);
    }
}
