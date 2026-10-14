package com.acme.finance.investor.fund.target;

/** One step of the fund mapping calculation. */
public interface FundMappingAdjuster {
    String describe();

    double adjust(FundMapping item, double value);
}
