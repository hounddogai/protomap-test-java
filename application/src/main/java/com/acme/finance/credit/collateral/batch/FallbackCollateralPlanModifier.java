package com.acme.finance.credit.collateral.batch;

/** One step of the fallback collateral plan calculation. */
public interface FallbackCollateralPlanModifier {
    String describe();

    double adjust(FallbackCollateralPlan item, double value);
}
