package com.acme.finance.investor.distribution.snapshot;

/** One step of the tiered distribution budget calculation. */
public interface TieredDistributionBudgetAdjuster {
    String describe();

    double adjust(TieredDistributionBudget item, double value);
}
