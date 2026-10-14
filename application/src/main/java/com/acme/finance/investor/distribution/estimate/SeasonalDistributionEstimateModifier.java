package com.acme.finance.investor.distribution.estimate;

/** One step of the seasonal distribution estimate calculation. */
public interface SeasonalDistributionEstimateModifier {
    String describe();

    double adjust(SeasonalDistributionEstimate item, double value);
}
