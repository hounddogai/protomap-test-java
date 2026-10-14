package com.acme.finance.investor.fund.preference;

/** One step of the fund request calculation. */
public interface FundRequestStep {
    String describe();

    double adjust(FundRequest item, double value);
}
