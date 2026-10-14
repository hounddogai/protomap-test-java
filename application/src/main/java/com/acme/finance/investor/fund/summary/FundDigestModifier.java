package com.acme.finance.investor.fund.summary;

/** One step of the fund digest calculation. */
public interface FundDigestModifier {
    String describe();

    double adjust(FundDigest item, double value);
}
