package com.acme.finance.investor.fund.metric;

/** One step of the fund score calculation. */
public interface FundScoreStep {
    String describe();

    double adjust(FundScore item, double value);
}
