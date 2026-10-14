package com.acme.finance.credit.collateral.collateralcycle;

/** One step of the adaptive collateral claim calculation. */
public interface AdaptiveCollateralClaimFactor {
    String describe();

    double adjust(AdaptiveCollateralClaim item, double value);
}
