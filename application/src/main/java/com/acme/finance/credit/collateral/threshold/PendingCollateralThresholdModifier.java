package com.acme.finance.credit.collateral.threshold;

/** One step of the pending collateral threshold calculation. */
public interface PendingCollateralThresholdModifier {
    String describe();

    double adjust(PendingCollateralThreshold item, double value);
}
