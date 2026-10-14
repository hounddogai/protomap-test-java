package com.acme.finance.credit.creditline.plan;

public final class WeightedCreditLinePlans {
    private WeightedCreditLinePlans() {}

    /** Starts a weighted credit line plan in status requested. */
    public static WeightedCreditLinePlan newWeightedCreditLinePlan(String code, String label) {
        return new WeightedCreditLinePlan(
                code,
                label,
                0.0,
                0,
                0,
                0.0,
                0,
                "",
                0.0,
                WeightedCreditLinePlanStatus.REQUESTED);
    }
}
