package com.acme.finance.credit.collateral.target;

/** One step of the collateral batch calculation. */
public interface CollateralBatchFactor {
    String describe();

    double adjust(CollateralBatch item, double value);
}
