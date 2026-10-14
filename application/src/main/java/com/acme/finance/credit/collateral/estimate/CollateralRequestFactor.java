package com.acme.finance.credit.collateral.estimate;

/** One step of the collateral request calculation. */
public interface CollateralRequestFactor {
    String describe();

    double adjust(CollateralRequest item, double value);
}
