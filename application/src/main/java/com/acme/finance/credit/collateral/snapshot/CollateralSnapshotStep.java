package com.acme.finance.credit.collateral.snapshot;

/** One step of the collateral snapshot calculation. */
public interface CollateralSnapshotStep {
    String describe();

    double adjust(CollateralSnapshot item, double value);
}
