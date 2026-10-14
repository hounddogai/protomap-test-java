package com.acme.finance.investor.distribution.adjustment;

/** One step of the distribution record calculation. */
public interface DistributionRecordAdjuster {
    String describe();

    double adjust(DistributionRecord item, double value);
}
