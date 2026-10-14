package com.acme.finance.spendctl.spendlimit.bundle;

/** One step of the default spend limit claim calculation. */
public interface DefaultSpendLimitClaimAdjuster {
    String describe();

    double adjust(DefaultSpendLimitClaim item, double value);
}
