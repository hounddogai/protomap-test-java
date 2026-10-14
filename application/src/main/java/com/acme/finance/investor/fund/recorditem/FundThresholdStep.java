package com.acme.finance.investor.fund.recorditem;

/** One step of the fund threshold calculation. */
public interface FundThresholdStep {
    String describe();

    double adjust(FundThreshold item, double value);
}
