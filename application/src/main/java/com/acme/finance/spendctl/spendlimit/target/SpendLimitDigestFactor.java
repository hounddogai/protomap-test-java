package com.acme.finance.spendctl.spendlimit.target;

/** One step of the spend limit digest calculation. */
public interface SpendLimitDigestFactor {
    String describe();

    double adjust(SpendLimitDigest item, double value);
}
