package com.acme.finance.taxops.withholding.forecast;

public final class WithholdingPlans {
    private WithholdingPlans() {}

    /** Starts a withholding plan in status created. */
    public static WithholdingPlan newWithholdingPlan(String code, String name) {
        return new WithholdingPlan(code, name, false, 0.0, "", WithholdingPlanStatus.CREATED);
    }
}
