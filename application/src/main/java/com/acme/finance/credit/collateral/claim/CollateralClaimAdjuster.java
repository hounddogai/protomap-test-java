package com.acme.finance.credit.collateral.claim;

/** One step of the collateral claim calculation. */
public interface CollateralClaimAdjuster {
    String describe();

    double adjust(CollateralClaim item, double value);
}
