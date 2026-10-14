package com.acme.finance.credit.collateral.cycle;

/** One step of the seasonal collateral cycle calculation. */
public interface SeasonalCollateralCycleStep {
    String describe();

    double adjust(SeasonalCollateralCycle item, double value);
}
