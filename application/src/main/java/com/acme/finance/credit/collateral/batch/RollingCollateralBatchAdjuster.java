package com.acme.finance.credit.collateral.batch;

/** One step of the rolling collateral batch calculation. */
public interface RollingCollateralBatchAdjuster {
    String describe();

    double adjust(RollingCollateralBatch item, double value);
}
