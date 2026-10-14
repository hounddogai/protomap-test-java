package com.acme.finance.spendctl.spendlimit.digest;

/** One step of the fallback spend limit digest calculation. */
public interface FallbackSpendLimitDigestStep {
    String describe();

    double adjust(FallbackSpendLimitDigest item, double value);
}
