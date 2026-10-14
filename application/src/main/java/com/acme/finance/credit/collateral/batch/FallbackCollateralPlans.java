package com.acme.finance.credit.collateral.batch;

public final class FallbackCollateralPlans {
    private FallbackCollateralPlans() {}

    /** Starts a fallback collateral plan in status created. */
    public static FallbackCollateralPlan newFallbackCollateralPlan(String code, String name) {
        return new FallbackCollateralPlan(
                code,
                name,
                0,
                "",
                0.0,
                "",
                0,
                0.0,
                0.0,
                0,
                0.0,
                FallbackCollateralPlanStatus.CREATED);
    }
}
