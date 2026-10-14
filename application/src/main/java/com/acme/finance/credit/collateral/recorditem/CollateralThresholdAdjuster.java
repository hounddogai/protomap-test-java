package com.acme.finance.credit.collateral.recorditem;

/** One step of the collateral threshold calculation. */
public interface CollateralThresholdAdjuster {
    String describe();

    double adjust(CollateralThreshold item, double value);
}
