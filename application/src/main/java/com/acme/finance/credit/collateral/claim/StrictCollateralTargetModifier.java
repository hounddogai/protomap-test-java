package com.acme.finance.credit.collateral.claim;

/** One step of the strict collateral target calculation. */
public interface StrictCollateralTargetModifier {
    String describe();

    double adjust(StrictCollateralTarget item, double value);
}
