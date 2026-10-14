package com.acme.finance.investor.fund.fundmetric;

/** One step of the capped fund target calculation. */
public interface CappedFundTargetFactor {
    String describe();

    double adjust(CappedFundTarget item, double value);
}
