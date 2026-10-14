package com.acme.finance.investor.fund.target;

/** One step of the fund group calculation. */
public interface FundGroupFactor {
    String describe();

    double adjust(FundGroup item, double value);
}
