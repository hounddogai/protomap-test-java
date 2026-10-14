package com.acme.finance.investor.capitalcall.budget;

/** One step of the capital call digest calculation. */
public interface CapitalCallDigestFactor {
    String describe();

    double adjust(CapitalCallDigest item, double value);
}
