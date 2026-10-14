package com.acme.finance.credit.collateral.recorditem;

/** One step of the collateral override calculation. */
public interface CollateralOverrideFactor {
    String describe();

    double adjust(CollateralOverride item, double value);
}
