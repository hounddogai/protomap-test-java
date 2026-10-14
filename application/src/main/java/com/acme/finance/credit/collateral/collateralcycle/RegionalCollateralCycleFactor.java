package com.acme.finance.credit.collateral.collateralcycle;

/** One step of the regional collateral cycle calculation. */
public interface RegionalCollateralCycleFactor {
    String describe();

    double adjust(RegionalCollateralCycle item, double value);
}
