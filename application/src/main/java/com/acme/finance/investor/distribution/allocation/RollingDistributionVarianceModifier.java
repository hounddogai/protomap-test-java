package com.acme.finance.investor.distribution.allocation;

/** One step of the rolling distribution variance calculation. */
public interface RollingDistributionVarianceModifier {
    String describe();

    double adjust(RollingDistributionVariance item, double value);
}
