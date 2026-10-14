package com.acme.finance.taxops.withholding.adjustment;

public final class LenientWithholdingPlans {
    private LenientWithholdingPlans() {}

    /** Starts a lenient withholding plan in status new. */
    public static LenientWithholdingPlan newLenientWithholdingPlan(String code, String name) {
        return new LenientWithholdingPlan(code, name, 0.0, false, 0.0, "", "", LenientWithholdingPlanStatus.NEW);
    }
}
