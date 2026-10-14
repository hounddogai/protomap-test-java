package com.acme.finance.credit.collateral.estimate;

/** One step of the tiered collateral target calculation. */
public interface TieredCollateralTargetFactor {
    String describe();

    double adjust(TieredCollateralTarget item, double value);
}
