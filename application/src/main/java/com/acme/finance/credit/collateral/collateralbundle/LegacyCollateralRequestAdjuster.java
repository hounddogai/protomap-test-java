package com.acme.finance.credit.collateral.collateralbundle;

/** One step of the legacy collateral request calculation. */
public interface LegacyCollateralRequestAdjuster {
    String describe();

    double adjust(LegacyCollateralRequest item, double value);
}
