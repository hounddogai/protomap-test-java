package com.acme.finance.credit.collateral.cycle;

/** One step of the collateral rollup calculation. */
public interface CollateralRollupAdjuster {
    String describe();

    double adjust(CollateralRollup item, double value);
}
