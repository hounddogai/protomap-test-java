package com.acme.finance.credit.collateral.segment;

/** One step of the lenient collateral digest calculation. */
public interface LenientCollateralDigestFactor {
    String describe();

    double adjust(LenientCollateralDigest item, double value);
}
