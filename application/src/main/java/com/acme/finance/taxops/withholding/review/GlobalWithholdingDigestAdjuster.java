package com.acme.finance.taxops.withholding.review;

/** One step of the global withholding digest calculation. */
public interface GlobalWithholdingDigestAdjuster {
    String describe();

    double adjust(GlobalWithholdingDigest item, double value);
}
