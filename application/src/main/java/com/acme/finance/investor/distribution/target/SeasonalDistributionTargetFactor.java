package com.acme.finance.investor.distribution.target;

/** One step of the seasonal distribution target calculation. */
public interface SeasonalDistributionTargetFactor {
    String describe();

    double adjust(SeasonalDistributionTarget item, double value);
}
