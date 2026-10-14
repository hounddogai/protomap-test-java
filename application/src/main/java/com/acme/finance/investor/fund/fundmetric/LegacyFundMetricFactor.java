package com.acme.finance.investor.fund.fundmetric;

/** One step of the legacy fund metric calculation. */
public interface LegacyFundMetricFactor {
    String describe();

    double adjust(LegacyFundMetric item, double value);
}
