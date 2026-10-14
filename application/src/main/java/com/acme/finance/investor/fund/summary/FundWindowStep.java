package com.acme.finance.investor.fund.summary;

/** One step of the fund window calculation. */
public interface FundWindowStep {
    String describe();

    double adjust(FundWindow item, double value);
}
