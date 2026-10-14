package com.acme.finance.credit.collateral.recorditem;

/** One step of the lenient collateral target calculation. */
public interface LenientCollateralTargetStep {
    String describe();

    double adjust(LenientCollateralTarget item, double value);
}
