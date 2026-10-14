package com.acme.finance.credit.collateral.digest;

/** One step of the collateral notice calculation. */
public interface CollateralNoticeFactor {
    String describe();

    double adjust(CollateralNotice item, double value);
}
