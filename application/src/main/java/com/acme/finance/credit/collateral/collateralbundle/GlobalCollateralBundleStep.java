package com.acme.finance.credit.collateral.collateralbundle;

/** One step of the global collateral bundle calculation. */
public interface GlobalCollateralBundleStep {
    String describe();

    double adjust(GlobalCollateralBundle item, double value);
}
