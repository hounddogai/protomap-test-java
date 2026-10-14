package com.acme.finance.investor.fund.variance;

/** One step of the scheduled fund variance calculation. */
public interface ScheduledFundVarianceFactor {
    String describe();

    double adjust(ScheduledFundVariance item, double value);
}
