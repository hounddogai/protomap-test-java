package com.acme.finance.credit.collateral.bundle;

/** One step of the batched collateral bundle calculation. */
public interface BatchedCollateralBundleModifier {
    String describe();

    double adjust(BatchedCollateralBundle item, double value);
}
