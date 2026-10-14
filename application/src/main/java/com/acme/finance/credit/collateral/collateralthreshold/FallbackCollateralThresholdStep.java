package com.acme.finance.credit.collateral.collateralthreshold;

/** One step of the fallback collateral threshold calculation. */
public interface FallbackCollateralThresholdStep {
    String describe();

    double adjust(FallbackCollateralThreshold item, double value);
}
