package com.acme.finance.taxops.withholding.template;

/** One step of the fallback withholding digest calculation. */
public interface FallbackWithholdingDigestAdjuster {
    String describe();

    double adjust(FallbackWithholdingDigest item, double value);
}
