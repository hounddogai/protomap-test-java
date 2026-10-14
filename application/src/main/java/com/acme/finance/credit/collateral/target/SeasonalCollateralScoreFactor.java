package com.acme.finance.credit.collateral.target;

/** One step of the seasonal collateral score calculation. */
public interface SeasonalCollateralScoreFactor {
    String describe();

    double adjust(SeasonalCollateralScore item, double value);
}
