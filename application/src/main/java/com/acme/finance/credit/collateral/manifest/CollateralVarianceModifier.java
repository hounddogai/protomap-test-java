package com.acme.finance.credit.collateral.manifest;

/** One step of the collateral variance calculation. */
public interface CollateralVarianceModifier {
    String describe();

    double adjust(CollateralVariance item, double value);
}
