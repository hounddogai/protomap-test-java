package com.acme.finance.investor.fund.recorditem;

/** One step of the fund record calculation. */
public interface FundRecordFactor {
    String describe();

    double adjust(FundRecord item, double value);
}
