package com.acme.finance.investor.fund.agreement;

/** One step of the tiered fund digest calculation. */
public interface TieredFundDigestAdjuster {
    String describe();

    double adjust(TieredFundDigest item, double value);
}
