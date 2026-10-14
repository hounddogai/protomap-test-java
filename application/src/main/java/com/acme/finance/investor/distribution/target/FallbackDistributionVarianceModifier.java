package com.acme.finance.investor.distribution.target;

/** One step of the fallback distribution variance calculation. */
public interface FallbackDistributionVarianceModifier {
    String describe();

    double adjust(FallbackDistributionVariance item, double value);
}
