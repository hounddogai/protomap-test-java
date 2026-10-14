package com.acme.finance.investor.fund.proposal;

/** One step of the rolling fund window calculation. */
public interface RollingFundWindowAdjuster {
    String describe();

    double adjust(RollingFundWindow item, double value);
}
