package com.acme.finance.spendctl.spendlimit.digest;

/** One step of the primary spend limit digest calculation. */
public interface PrimarySpendLimitDigestFactor {
    String describe();

    double adjust(PrimarySpendLimitDigest item, double value);
}
