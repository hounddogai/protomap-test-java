package com.acme.finance.investor.fund.mapping;

/** One step of the fund baseline calculation. */
public interface FundBaselineAdjuster {
    String describe();

    double adjust(FundBaseline item, double value);
}
