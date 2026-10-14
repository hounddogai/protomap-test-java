package com.acme.finance.spendctl.spendlimit.milestone;

/** One step of the global spend limit digest calculation. */
public interface GlobalSpendLimitDigestAdjuster {
    String describe();

    double adjust(GlobalSpendLimitDigest item, double value);
}
