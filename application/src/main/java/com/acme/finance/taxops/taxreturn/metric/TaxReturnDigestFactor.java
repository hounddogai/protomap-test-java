package com.acme.finance.taxops.taxreturn.metric;

/** One step of the tax return digest calculation. */
public interface TaxReturnDigestFactor {
    String describe();

    double adjust(TaxReturnDigest item, double value);
}
