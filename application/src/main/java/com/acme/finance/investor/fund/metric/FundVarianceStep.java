package com.acme.finance.investor.fund.metric;

/** One step of the fund variance calculation. */
public interface FundVarianceStep {
    String describe();

    double adjust(FundVariance item, double value);
}
