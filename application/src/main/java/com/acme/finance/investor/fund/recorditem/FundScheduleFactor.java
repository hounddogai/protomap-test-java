package com.acme.finance.investor.fund.recorditem;

/** One step of the fund schedule calculation. */
public interface FundScheduleFactor {
    String describe();

    double adjust(FundSchedule item, double value);
}
