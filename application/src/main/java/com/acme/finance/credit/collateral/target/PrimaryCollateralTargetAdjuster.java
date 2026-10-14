package com.acme.finance.credit.collateral.target;

/** One step of the primary collateral target calculation. */
public interface PrimaryCollateralTargetAdjuster {
    String describe();

    double adjust(PrimaryCollateralTarget item, double value);
}
