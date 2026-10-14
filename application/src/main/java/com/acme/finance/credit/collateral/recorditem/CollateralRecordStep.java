package com.acme.finance.credit.collateral.recorditem;

/** One step of the collateral record calculation. */
public interface CollateralRecordStep {
    String describe();

    double adjust(CollateralRecord item, double value);
}
