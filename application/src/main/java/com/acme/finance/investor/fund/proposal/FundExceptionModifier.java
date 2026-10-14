package com.acme.finance.investor.fund.proposal;

/** One step of the fund exception calculation. */
public interface FundExceptionModifier {
    String describe();

    double adjust(FundException item, double value);
}
