package com.acme.finance.credit.collateral.baseline;

/** One step of the collateral cycle calculation. */
public interface CollateralCycleStep {
    String describe();

    double adjust(CollateralCycle item, double value);
}
