package com.acme.finance.investor.distribution.mapping;

/** One step of the strict distribution summary calculation. */
public interface StrictDistributionSummaryStep {
    String describe();

    double adjust(StrictDistributionSummary item, double value);
}
