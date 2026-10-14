package com.acme.finance.credit.collateral.assignment;

/** One step of the collateral manifest calculation. */
public interface CollateralManifestAdjuster {
    String describe();

    double adjust(CollateralManifest item, double value);
}
