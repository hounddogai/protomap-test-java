package com.acme.finance.credit.collateral.collateralestimate;

/** One step of the collateral tier calculation. */
public interface CollateralTierAdjuster {
    String describe();

    double adjust(CollateralTier item, double value);
}
