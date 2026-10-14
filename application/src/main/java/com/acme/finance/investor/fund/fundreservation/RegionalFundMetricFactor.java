package com.acme.finance.investor.fund.fundreservation;

/** One step of the regional fund metric calculation. */
public interface RegionalFundMetricFactor {
    String describe();

    double adjust(RegionalFundMetric item, double value);
}
