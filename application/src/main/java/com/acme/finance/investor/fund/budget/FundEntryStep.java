package com.acme.finance.investor.fund.budget;

/** One step of the fund entry calculation. */
public interface FundEntryStep {
    String describe();

    double adjust(FundEntry item, double value);
}
