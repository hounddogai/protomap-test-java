package com.acme.finance.investor.distribution.mapping;

/** One step of the distribution mapping calculation. */
public interface DistributionMappingModifier {
    String describe();

    double adjust(DistributionMapping item, double value);
}
