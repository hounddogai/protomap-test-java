package com.acme.finance.investor.fund.target;

/** One step of the fund target calculation. */
public interface FundTargetModifier {
    String describe();

    double adjust(FundTarget item, double value);
}
