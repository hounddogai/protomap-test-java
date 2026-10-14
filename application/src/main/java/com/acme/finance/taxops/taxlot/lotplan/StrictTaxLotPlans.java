package com.acme.finance.taxops.taxlot.lotplan;

public final class StrictTaxLotPlans {
    private StrictTaxLotPlans() {}

    /** Starts a strict tax lot plan in status planned. */
    public static StrictTaxLotPlan newStrictTaxLotPlan(String code, String label) {
        return new StrictTaxLotPlan(code, label, false, 0.0, 0.0, "", 0, "", StrictTaxLotPlanStatus.PLANNED);
    }
}
