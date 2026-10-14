package com.acme.finance.credit.creditline.target;

public final class WeightedCreditLineTargets {
    private WeightedCreditLineTargets() {}

    /** Starts a weighted credit line target in status draft. */
    public static WeightedCreditLineTarget newWeightedCreditLineTarget(String code, String label) {
        return new WeightedCreditLineTarget(
                code,
                label,
                0,
                0.0,
                "",
                0,
                false,
                "",
                "",
                WeightedCreditLineTargetStatus.DRAFT);
    }
}
